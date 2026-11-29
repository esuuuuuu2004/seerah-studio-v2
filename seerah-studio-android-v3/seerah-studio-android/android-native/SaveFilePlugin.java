package com.seerah.studio;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.io.OutputStream;

@CapacitorPlugin(name = "SaveFile")
public class SaveFilePlugin extends Plugin {
  @PluginMethod
  public void save(PluginCall call) {
    if (Build.VERSION.SDK_INT < 29) { call.reject("needs Android 10+"); return; }
    try {
      ContentResolver r = getContext().getContentResolver();
      String uriStr = call.getString("uri", "");
      Uri u;
      if (uriStr == null || uriStr.isEmpty()) {
        ContentValues v = new ContentValues();
        v.put(MediaStore.MediaColumns.DISPLAY_NAME, call.getString("name"));
        v.put(MediaStore.MediaColumns.MIME_TYPE, call.getString("mime", "application/octet-stream"));
        v.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
        v.put(MediaStore.MediaColumns.IS_PENDING, 1);
        u = r.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
      } else {
        u = Uri.parse(uriStr);
      }
      OutputStream o = r.openOutputStream(u, "wa");
      o.write(Base64.decode(call.getString("data"), Base64.DEFAULT));
      o.close();
      if (Boolean.TRUE.equals(call.getBoolean("done", false))) {
        ContentValues v = new ContentValues();
        v.put(MediaStore.MediaColumns.IS_PENDING, 0);
        r.update(u, v, null, null);
      }
      JSObject res = new JSObject();
      res.put("uri", u.toString());
      call.resolve(res);
    } catch (Exception e) {
      call.reject(String.valueOf(e.getMessage()));
    }
  }
}

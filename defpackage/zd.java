package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;

/* loaded from: classes2.dex */
public final class zd implements knc {
    public final Context b;
    public final cla c;
    public final ka7 e;
    public final String d = "MAX";
    public final r7e f = new r7e(new c6(5, this));

    public zd(Context context, cla claVar, ka7 ka7Var) {
        this.b = context;
        this.c = claVar;
        this.e = ka7Var;
    }

    public final Uri c(lnc lncVar, String str) {
        String strD = lncVar.d();
        int iA = lncVar.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file = new File(strD, this.d);
        wia[] wiaVarArr = {new wia("_display_name", str), new wia("mime_type", us8.f(iA)), new wia("date_added", Long.valueOf(jCurrentTimeMillis)), new wia("date_modified", Long.valueOf(jCurrentTimeMillis)), new wia("relative_path", file + File.separator)};
        ContentValues contentValues = new ContentValues(5);
        for (int i = 0; i < 5; i++) {
            wia wiaVar = wiaVarArr[i];
            String str2 = (String) wiaVar.a;
            Object obj = wiaVar.b;
            if (obj == null) {
                contentValues.putNull(str2);
            } else if (obj instanceof String) {
                contentValues.put(str2, (String) obj);
            } else if (obj instanceof Integer) {
                contentValues.put(str2, (Integer) obj);
            } else if (obj instanceof Long) {
                contentValues.put(str2, (Long) obj);
            } else if (obj instanceof Boolean) {
                contentValues.put(str2, (Boolean) obj);
            } else if (obj instanceof Float) {
                contentValues.put(str2, (Float) obj);
            } else if (obj instanceof Double) {
                contentValues.put(str2, (Double) obj);
            } else if (obj instanceof byte[]) {
                contentValues.put(str2, (byte[]) obj);
            } else if (obj instanceof Byte) {
                contentValues.put(str2, (Byte) obj);
            } else {
                if (!(obj instanceof Short)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                }
                contentValues.put(str2, (Short) obj);
            }
        }
        Integer numE = lncVar.e();
        if (numE != null) {
            contentValues.put("_size", Integer.valueOf(numE.intValue()));
        }
        Integer width = lncVar.getWidth();
        if (width != null) {
            contentValues.put("width", Integer.valueOf(width.intValue()));
        }
        Integer height = lncVar.getHeight();
        if (height != null) {
            contentValues.put("height", Integer.valueOf(height.intValue()));
        }
        contentValues.put("is_pending", (Integer) 1);
        r7e r7eVar = this.f;
        Uri uriInsert = ((ContentResolver) r7eVar.getValue()).insert(lncVar.c(), contentValues);
        if (uriInsert == null) {
            return null;
        }
        lncVar.b((ContentResolver) r7eVar.getValue(), uriInsert);
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        ((ContentResolver) r7eVar.getValue()).update(uriInsert, contentValues, null, null);
        Context context = this.b;
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uriInsert);
        intent.addFlags(1);
        try {
            context.sendBroadcast(intent);
        } catch (Exception e) {
            jnc jncVar = jnc.a;
            udd.s(jnc.b, "sendBroadcastToGallery: failed for uri " + uriInsert, e);
        }
        return uriInsert;
    }
}

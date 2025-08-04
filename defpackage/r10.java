package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.util.Base64;
import android.util.LruCache;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes2.dex */
public final class r10 implements wz {
    public final Context a;
    public final b00 b;
    public final zpc c;
    public final HashMap d = new HashMap();
    public final Map e = Collections.synchronizedMap(new q16(200, 0));
    public final LruCache f = new LruCache(200);
    public final HashSet g = new HashSet();
    public final n83 h = new n83();

    public r10(Context context, b00 b00Var, zpc zpcVar) {
        this.a = context;
        this.b = b00Var;
        this.c = zpcVar;
    }

    public final Uri a(o10 o10Var) {
        a10 a10Var;
        b00 b00Var = this.b;
        b00Var.getClass();
        Uri uri = (Uri) b00Var.d.get(o10Var.q);
        if (uri != null) {
            return uri;
        }
        boolean zI = o10Var.i();
        v00 v00Var = o10Var.j;
        if (zI || ete.L(o10Var)) {
            return at7.x((ete.L(o10Var) ? v00Var.d.d : o10Var.d).d);
        }
        if (o10Var.f() || ete.J(o10Var)) {
            return at7.x((ete.J(o10Var) ? v00Var.d.b : o10Var.b).a());
        }
        if (!o10Var.g() || (a10Var = o10Var.g.f) == null) {
            return uri;
        }
        return at7.x(a10Var != null ? a10Var.a() : null);
    }

    public final BitmapDrawable b(o10 o10Var, boolean z) {
        o10 o10Var2;
        q10 q10Var = new q10(o10Var.q, z);
        Map map = this.e;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) map.get(q10Var);
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        v00 v00Var = o10Var.j;
        if (v00Var != null && (o10Var2 = v00Var.d) != null) {
            o10Var = o10Var2;
        }
        byte[] bArrA = ete.A(o10Var);
        if (bArrA == null || bArrA.length == 0) {
            return null;
        }
        if (z) {
            try {
                this.c.getClass();
            } catch (Exception e) {
                udd.s("r10", "AttachmentsPreviewCache:", e);
            }
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrA, 0, bArrA.length);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.a.getResources(), bitmapDecodeByteArray);
        map.put(q10Var, bitmapDrawable2);
        return bitmapDrawable2;
    }

    public final Uri c(o10 o10Var, boolean z) {
        o10 o10Var2;
        q10 q10Var = new q10(o10Var.q, z);
        LruCache lruCache = this.f;
        Uri uri = (Uri) lruCache.get(q10Var);
        if (uri != null) {
            return uri;
        }
        v00 v00Var = o10Var.j;
        if (v00Var != null && (o10Var2 = v00Var.d) != null) {
            o10Var = o10Var2;
        }
        byte[] bArrA = ete.A(o10Var);
        if (bArrA == null || bArrA.length == 0) {
            return null;
        }
        if (z) {
            try {
                this.c.getClass();
            } catch (Exception e) {
                udd.s("r10", "AttachmentsPreviewCache:", e);
            }
        }
        Uri uri2 = Uri.parse("data:image/png;base64," + Base64.encodeToString(bArrA, 2));
        lruCache.put(q10Var, uri2);
        return uri2;
    }
}

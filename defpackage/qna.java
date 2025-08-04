package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class qna {
    public static final String[] d = {"android.permission.READ_CONTACTS", "android.permission.GET_ACCOUNTS"};
    public static final String[] e = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};
    public static final String[] f = {"android.permission.READ_CONTACTS"};
    public static final String[] g = {"android.permission.WRITE_CONTACTS"};
    public static final String[] h = {"android.permission.RECORD_AUDIO"};
    public static final String[] i = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.READ_PHONE_STATE"};
    public static final String[] j = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    public static final String[] k = {"android.permission.POST_NOTIFICATIONS"};
    public static final String[] l;
    public static final String[] m;
    public static final String[] n;
    public static final String[] o;
    public static final String[] p;
    public final Context a;
    public final x0f b;
    public final otf c;

    static {
        String[] strArr;
        String[] strArr2 = {"android.permission.CAMERA"};
        l = strArr2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            strArr = new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        } else if (i2 >= 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"};
        } else {
            knc.a.getClass();
            strArr = jnc.c;
        }
        m = strArr;
        int length = strArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, length + 1);
        System.arraycopy(strArr2, 0, objArrCopyOf, length, 1);
        n = (String[]) objArrCopyOf;
        o = new String[]{"android.permission.USE_FULL_SCREEN_INTENT"};
        p = new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
    }

    public qna(Context context, x0f x0fVar) {
        this.a = context;
        this.b = x0fVar;
        otf otfVar = new otf();
        otfVar.a = context;
        otfVar.b = new r7e(new qk8(23, otfVar));
        this.c = otfVar;
    }

    public static boolean i(jrf jrfVar, String[] strArr) {
        for (String str : strArr) {
            if (jrfVar.f(str)) {
                return true;
            }
        }
        return false;
    }

    public static void j(jrf jrfVar, String[] strArr, int[] iArr, int i2, int i3) {
        int i4;
        ds dsVar = new ds(2, new ke(1, strArr));
        int iS = ju7.S(q23.H(dsVar, 10));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        Iterator it = dsVar.iterator();
        while (true) {
            gp4 gp4Var = (gp4) it;
            boolean z = false;
            if (!gp4Var.b.hasNext()) {
                break;
            }
            uv6 uv6Var = (uv6) gp4Var.next();
            int i5 = uv6Var.a;
            String str = (String) uv6Var.b;
            if (iArr[i5] == 0) {
                z = true;
            }
            linkedHashMap.put(str, Boolean.valueOf(z));
        }
        Object obj = linkedHashMap.get("android.permission.READ_MEDIA_VIDEO");
        Boolean bool = Boolean.TRUE;
        if ((hhd.f(obj, bool) && hhd.f(linkedHashMap.get("android.permission.READ_MEDIA_IMAGES"), bool)) || hhd.f(linkedHashMap.get("android.permission.READ_MEDIA_VISUAL_USER_SELECTED"), bool)) {
            return;
        }
        knc.a.getClass();
        for (String str2 : jnc.c) {
            if (!hhd.f(linkedHashMap.get("android.permission.READ_MEDIA_VIDEO"), Boolean.TRUE)) {
                jrfVar.g(i2, i3);
                return;
            }
        }
    }

    public static boolean k(jrf jrfVar, String[] strArr, int[] iArr, String[] strArr2, int i2, int i3) {
        for (String str : strArr2) {
            int iA0 = cs.a0(strArr, str);
            Integer numValueOf = Integer.valueOf(iA0);
            if (iA0 < 0) {
                numValueOf = null;
            }
            if (numValueOf == null || iArr[numValueOf.intValue()] != 0) {
                if (i(jrfVar, strArr2)) {
                    udd.q("qna", "some permissions denied");
                } else {
                    jrfVar.g(i2, i3);
                    udd.q("qna", "some permissions denied forever");
                }
                return false;
            }
        }
        udd.q("qna", "all permissions granted");
        return true;
    }

    public static /* synthetic */ boolean l(qna qnaVar, jrf jrfVar, String[] strArr, int[] iArr, String[] strArr2, int i2, int i3) {
        qnaVar.getClass();
        return k(jrfVar, strArr, iArr, strArr2, i2, i3);
    }

    public final boolean a(boolean z, jrf jrfVar) {
        if (b(i)) {
            return true;
        }
        String[] strArr = h;
        if (!z && b(strArr)) {
            return true;
        }
        if (z) {
            String[] strArr2 = l;
            Object[] objArrCopyOf = Arrays.copyOf(strArr, 2);
            System.arraycopy(strArr2, 0, objArrCopyOf, 1, 1);
            f(jrfVar, (String[]) objArrCopyOf, 178);
        } else {
            f(jrfVar, strArr, 178);
        }
        return false;
    }

    public final boolean b(String[] strArr) {
        for (String str : strArr) {
            if (d8.d(this.a, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean c() {
        if (!b(m)) {
            if (!(Build.VERSION.SDK_INT >= 34 ? b(new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}) : false)) {
                return false;
            }
        }
        return true;
    }

    public final void d(jrf jrfVar, String[] strArr, int i2, int i3, int i4, int i5) {
        otf otfVar = this.c;
        otfVar.getClass();
        int length = strArr.length;
        boolean z = false;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                z = true;
                break;
            }
            if (!((SharedPreferences) ((r7e) otfVar.b).getValue()).getBoolean(strArr[i6].concat("_req"), false)) {
                break;
            } else {
                i6++;
            }
        }
        if ((!z) || i(jrfVar, strArr)) {
            jrfVar.c(strArr, i2, i4, i3, i5);
        } else {
            f(jrfVar, strArr, i2);
        }
    }

    public final void e(jrf jrfVar) {
        d(jrfVar, e, 156, iub.permissions_contacts_request_rationale, iub.permissions_contacts_request, iub.permissions_dialog_enable_access);
    }

    public final void f(jrf jrfVar, String[] strArr, int i2) {
        jrfVar.e(i2, strArr);
        SharedPreferences.Editor editorEdit = ((SharedPreferences) ((r7e) this.c.b).getValue()).edit();
        for (String str : strArr) {
            editorEdit.putBoolean(str + "_req", true);
        }
        editorEdit.apply();
    }

    public final void g(jrf jrfVar) {
        String[] strArr = l;
        int i2 = iub.permissions_camera_request_photo;
        int i3 = baa.a;
        int i4 = baa.g;
        if (i(jrfVar, strArr)) {
            jrfVar.c(strArr, 158, i3, i2, i4);
        } else {
            f(jrfVar, strArr, 158);
        }
    }

    public final void h(jrf jrfVar) {
        String[] strArr = l;
        int i2 = iub.permissions_camera_request_video;
        int i3 = baa.a;
        int i4 = baa.g;
        if (i(jrfVar, strArr)) {
            jrfVar.c(strArr, 159, i3, i2, i4);
        } else {
            f(jrfVar, strArr, 159);
        }
    }
}

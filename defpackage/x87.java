package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.ImageReader;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import net.jpountz.lz4.LZ4Factory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.IceCandidate;
import org.webrtc.SessionDescription;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public abstract class x87 {
    public static volatile LZ4Factory a;
    public static final float[][] b = {new float[]{1.0f, 0.0f, 0.0f, 1.0f}, new float[]{-1.0f, 0.0f, 0.0f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, -1.0f, 1.0f}};
    public static final Object c = new Object();

    public static x66 A(ge1 ge1Var, IceCandidate[] iceCandidateArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (IceCandidate iceCandidate : iceCandidateArr) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("candidate", iceCandidate.sdp.replaceAll("(raddr|rport)\\s.+?\\s", ""));
            jSONObject.put("sdpMid", iceCandidate.sdpMid);
            jSONObject.put("sdpMLineIndex", iceCandidate.sdpMLineIndex);
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("candidates-removed", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        e(ge1Var, jSONObject3, true);
        jSONObject3.put("data", jSONObject2);
        return d(jSONObject3, "transmit-data");
    }

    public static void A0(MediaMetadataRetriever mediaMetadataRetriever) {
        if (mediaMetadataRetriever == null) {
            return;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable unused) {
        }
    }

    public static ArrayList B(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("roles")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    arrayList.add(je1.valueOf(jSONArrayOptJSONArray.getString(i)));
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return arrayList;
    }

    public static final boolean B0(String str, Bundle bundle) {
        Boolean boolS0 = s0(str, bundle);
        if (boolS0 != null) {
            return boolS0.booleanValue();
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public static x66 C(g7e g7eVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "switch-room");
        if (g7eVar == null) {
            return new x66(jSONObject);
        }
        w2d w2dVar = g7eVar.a;
        if (w2dVar != null && (w2dVar instanceof v2d)) {
            jSONObject.put("toRoomId", ((v2d) w2dVar).a);
        }
        ge1 ge1Var = g7eVar.b;
        if (ge1Var != null) {
            jSONObject.put("participantId", ge1Var.c());
        }
        return new x66(jSONObject);
    }

    public static final double C0(String str, Bundle bundle) {
        String string = bundle.getString(str);
        Double dValueOf = string != null ? Double.valueOf(Double.parseDouble(string)) : null;
        if (dValueOf != null) {
            return dValueOf.doubleValue();
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public static g90 D(g90 g90Var, Size size, Range range) {
        int i = g90Var.c;
        int width = size.getWidth();
        int height = size.getHeight();
        int i2 = g90Var.h;
        int i3 = g90Var.d;
        return new g90(g90Var.a, g90Var.b, t2f.c(i, i2, i2, i3, i3, width, g90Var.e, height, g90Var.f, range), g90Var.d, size.getWidth(), size.getHeight(), g90Var.g, g90Var.h, g90Var.i, g90Var.j);
    }

    public static final int D0(String str, Bundle bundle) {
        String string = bundle.getString(str);
        Integer numValueOf = string != null ? Integer.valueOf(Integer.parseInt(string)) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public static void E(hc7 hc7Var, boolean z) {
        if (hc7Var.getP1().d) {
            return;
        }
        hc7Var.getP1().d = true;
        Activity activity = hc7Var.getP1().b;
        if (activity != null) {
            Iterator it = R(hc7Var).iterator();
            while (it.hasNext()) {
                ((f8) it.next()).p(activity, z);
            }
        }
    }

    public static final long E0(String str, Bundle bundle) {
        Long lT0 = t0(str, bundle);
        if (lT0 != null) {
            return lT0.longValue();
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public static boolean F(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final long[] F0(String str, Bundle bundle) {
        return o23.t0(myc.U(new vqe(myc.L(h0e.r0(G0(str, bundle), new String[]{","}, true, 4), w24.a), x24.a)));
    }

    public static final boolean G(int i, int i2) {
        return i == i2;
    }

    public static final String G0(String str, Bundle bundle) {
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public static final void H(View view, int i, int i2) {
        Rect rect = new Rect();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new fne(view, rect, i, i2));
            return;
        }
        view.getHitRect(rect);
        if (rect.width() < i) {
            int iWidth = (i - rect.width()) / 2;
            rect.left -= iWidth;
            rect.right += iWidth;
        }
        if (rect.height() < i2) {
            int iHeight = (i2 - rect.height()) / 2;
            rect.top -= iHeight;
            rect.bottom += iHeight;
        }
        view.setTouchDelegate(new h55(rect, view));
    }

    public static e8c H0(float[] fArr, ws6 ws6Var) {
        ts6 ts6Var = new ts6();
        for (int i = 0; i < ws6Var.size(); i++) {
            float[] fArr2 = new float[4];
            Matrix.multiplyMV(fArr2, 0, fArr, 0, (float[]) ws6Var.get(i), 0);
            float f = fArr2[0];
            float f2 = fArr2[3];
            fArr2[0] = f / f2;
            fArr2[1] = fArr2[1] / f2;
            fArr2[2] = fArr2[2] / f2;
            fArr2[3] = 1.0f;
            ts6Var.d(fArr2);
        }
        return ts6Var.j();
    }

    public static void I(int i, View view, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.post(new a93(view, 0, 0, i, 0, viewGroup, 1));
    }

    public static ge1 J(JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("participantId");
        String strOptString = jSONObject.optString("participantType");
        return new ge1("GROUP".equals(strOptString) ? 2 : 1, jSONObject.optInt("deviceIdx"), jOptLong);
    }

    public static ge1 K(JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("id");
        String strOptString = jSONObject.optString("idType");
        return new ge1("GROUP".equals(strOptString) ? 2 : 1, jSONObject.optInt("deviceIdx"), jOptLong);
    }

    public static ema L(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        gma gmaVarA = null;
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("maxDimension");
        int iOptInt2 = jSONObjectOptJSONObject.optInt("maxBitrateK");
        int iOptInt3 = jSONObjectOptJSONObject.optInt("maxFramerate");
        String strOptString = jSONObjectOptJSONObject.optString("degradationPreference");
        try {
            gmaVarA = gma.a(jSONObjectOptJSONObject.getJSONObject("bitrates"));
        } catch (Exception unused) {
        }
        return new ema(iOptInt, iOptInt, iOptInt2, iOptInt3, strOptString, gmaVarA, 1, 0, "");
    }

    public static oy1 M(Context context) {
        vn1 vn1VarF;
        e4b e4bVar = e4b.f;
        synchronized (e4bVar.a) {
            vn1VarF = e4bVar.b;
            if (vn1VarF == null) {
                vn1VarF = hwf.f(new w48(e4bVar, 17, new hv1(context)));
                e4bVar.b = vn1VarF;
            }
        }
        pt1 pt1Var = new pt1(3, new c0(4, context));
        return ct0.N(vn1VarF, new e3(pt1Var), pa2.j());
    }

    public static LZ4Factory N() {
        if (a == null) {
            synchronized (x87.class) {
                try {
                    if (a == null) {
                        a = LZ4Factory.fastestInstance();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public static String O(k88 k88Var) {
        if (k88Var == null) {
            return null;
        }
        int i = qd6.a[k88Var.ordinal()];
        if (i == 1) {
            return "UNMUTE";
        }
        if (i == 2) {
            return "MUTE";
        }
        if (i == 3) {
            return "MUTE_PERMANENT";
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalArgumentException("Unknown media option state: " + k88Var);
    }

    public static ArrayList P(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                ge1 ge1VarB = ge1.b(jSONArrayOptJSONArray.getString(i));
                if (ge1VarB != null) {
                    arrayList.add(ge1VarB);
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public static f8 Q(hc7 hc7Var, ViewGroup viewGroup, Bundle bundle, fc7 fc7Var) throws SecurityException {
        Map map = hc7Var.getP1().j;
        LinkedHashMap linkedHashMap = ic7.a;
        f8 f8Var = (f8) map.get(Integer.valueOf(viewGroup.getId()));
        if (f8Var != null) {
            f8Var.Z(fc7Var, viewGroup);
            return f8Var;
        }
        f8 f8Var2 = new f8();
        f8Var2.Z(fc7Var, viewGroup);
        if (bundle != null) {
            StringBuilder sb = new StringBuilder("LifecycleHandler.routerState");
            ViewGroup viewGroup2 = f8Var2.i;
            sb.append(viewGroup2 != null ? viewGroup2.getId() : 0);
            Bundle bundle2 = bundle.getBundle(sb.toString());
            if (bundle2 != null) {
                f8Var2.N(bundle2);
            }
        }
        hc7Var.getP1().j.put(Integer.valueOf(viewGroup.getId()), f8Var2);
        return f8Var2;
    }

    public static List R(hc7 hc7Var) {
        return o23.s0(hc7Var.getP1().j.values());
    }

    public static String S(mzc mzcVar) {
        String str;
        String str2;
        w69 w69Var = mzcVar.a.c;
        if (w69Var != null) {
            str = ":m" + w69Var.a;
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        xm1 xm1Var = mzcVar.a;
        sb.append(xm1Var.b.c());
        sb.append(":");
        int i = qd6.b[xm1Var.a.ordinal()];
        if (i == 1) {
            str2 = "sCAMERA";
        } else if (i == 2) {
            str2 = "sSCREEN";
        } else if (i == 3) {
            str2 = "sMOVIE";
        } else if (i == 4) {
            str2 = "sSTREAM";
        } else {
            if (i != 5) {
                throw new RuntimeException("Unknown VideoTrackType");
            }
            str2 = "sANIMOJI";
        }
        return wn6.l(sb, str2, str);
    }

    public static int T(MediaMetadataRetriever mediaMetadataRetriever) {
        try {
            return Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Throwable th) {
            udd.s("x87", "getVideoBitrate: failed", th);
            return 0;
        }
    }

    public static long U(Context context, Uri uri) {
        MediaMetadataRetriever mediaMetadataRetriever;
        long j = 0;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            mediaMetadataRetriever = new MediaMetadataRetriever();
        } catch (Throwable th) {
            th = th;
        }
        try {
            mediaMetadataRetriever.setDataSource(context, uri);
            try {
                j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
            } catch (Throwable th2) {
                udd.s("x87", "getVideoDuration: failed ", th2);
            }
            A0(mediaMetadataRetriever);
            return j;
        } catch (Throwable th3) {
            th = th3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            try {
                udd.s("x87", "getVideoDuration from uri: failed", th);
                return j;
            } finally {
                A0(mediaMetadataRetriever2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.hi5 V(android.content.Context r14, android.net.Uri r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x87.V(android.content.Context, android.net.Uri):hi5");
    }

    public static Point W(MediaMetadataRetriever mediaMetadataRetriever) {
        try {
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            int i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i == 90 || i == 270) {
                strExtractMetadata2 = strExtractMetadata;
                strExtractMetadata = strExtractMetadata2;
            }
            return new Point(Integer.parseInt(strExtractMetadata), Integer.parseInt(strExtractMetadata2));
        } catch (Throwable th) {
            udd.s("x87", "getVideoSize: failed", th);
            return new Point(0, 0);
        }
    }

    public static void X(hc7 hc7Var, int i, int i2, Intent intent) {
        String str = (String) hc7Var.getP1().h.get(i);
        if (str != null) {
            Iterator it = R(hc7Var).iterator();
            while (it.hasNext()) {
                rr3 rr3VarF = ((f8) it.next()).f(str);
                if (rr3VarF != null) {
                    rr3VarF.onActivityResult(i, i2, intent);
                }
            }
        }
    }

    public static void Y(hc7 hc7Var, Context context) {
        if (context instanceof Activity) {
            hc7Var.getP1().b = (Activity) context;
        }
        hc7Var.getP1().d = false;
        if (hc7Var.getP1().e) {
            return;
        }
        hc7Var.getP1().e = true;
        int size = hc7Var.getP1().i.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                hma hmaVar = (hma) hc7Var.getP1().i.remove(size);
                hc7Var.j(hmaVar.a, hmaVar.b, hmaVar.c);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        Iterator it = R(hc7Var).iterator();
        while (it.hasNext()) {
            ((f8) it.next()).u();
        }
    }

    public static void Z(hc7 hc7Var, Bundle bundle) {
        SparseArray sparseArray;
        SparseArray sparseArray2;
        if (bundle == null) {
            return;
        }
        gc7 gc7VarC = hc7Var.getP1();
        e0e e0eVar = (e0e) bundle.getParcelable("LifecycleHandler.permissionRequests");
        if (e0eVar == null || (sparseArray = e0eVar.a) == null) {
            sparseArray = new SparseArray();
        }
        gc7VarC.g = sparseArray;
        gc7 gc7VarC2 = hc7Var.getP1();
        e0e e0eVar2 = (e0e) bundle.getParcelable("LifecycleHandler.activityRequests");
        if (e0eVar2 == null || (sparseArray2 = e0eVar2.a) == null) {
            sparseArray2 = new SparseArray();
        }
        gc7VarC2.h = sparseArray2;
        gc7 gc7VarC3 = hc7Var.getP1();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("LifecycleHandler.pendingPermissionRequests");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList();
        }
        gc7VarC3.i = parcelableArrayList;
    }

    public static Drawable a(Context context, int i, float f, boolean z) {
        return z ? new oo0(context, i, f, true, false) : new ColorDrawable(i);
    }

    public static void a0(hc7 hc7Var) {
        Activity activity = hc7Var.getP1().b;
        if (activity != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(hc7Var);
            ic7.a.remove(activity);
            E(hc7Var, false);
            hc7Var.getP1().b = null;
        }
        hc7Var.getP1().j.clear();
    }

    public static final az1 b(Context context) {
        return Build.VERSION.SDK_INT >= 30 ? new az1(context) : new bz1(context, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b0(defpackage.hc7 r1, android.view.MenuItem r2, defpackage.s16 r3) {
        /*
            java.util.List r1 = R(r1)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lb
            goto L22
        Lb:
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            f8 r0 = (defpackage.f8) r0
            boolean r0 = r0.w(r2)
            if (r0 == 0) goto Lf
            goto L2e
        L22:
            java.lang.Object r1 = r3.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L30
        L2e:
            r1 = 1
            goto L31
        L30:
            r1 = 0
        L31:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x87.b0(hc7, android.view.MenuItem, s16):boolean");
    }

    public static n3e c() {
        return new n3e(null);
    }

    public static void c0(hc7 hc7Var, int i, String[] strArr, int[] iArr) {
        String str = (String) hc7Var.getP1().g.get(i);
        if (str != null) {
            Iterator it = R(hc7Var).iterator();
            while (it.hasNext()) {
                rr3 rr3VarF = ((f8) it.next()).f(str);
                if (rr3VarF != null) {
                    rr3VarF.requestPermissionsResult(i, strArr, iArr);
                }
            }
        }
    }

    public static x66 d(JSONObject jSONObject, String str) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("command", str);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
            return new x66(jSONObject2);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void d0(hc7 hc7Var, Bundle bundle) {
        bundle.putParcelable("LifecycleHandler.permissionRequests", new e0e(hc7Var.getP1().g));
        bundle.putParcelable("LifecycleHandler.activityRequests", new e0e(hc7Var.getP1().h));
        bundle.putParcelableArrayList("LifecycleHandler.pendingPermissionRequests", hc7Var.getP1().i);
    }

    public static void e(ge1 ge1Var, JSONObject jSONObject, boolean z) {
        jSONObject.put("participantId", ge1Var.a);
        jSONObject.put("participantType", rf0.m(ge1Var.b));
        if (z) {
            jSONObject.put("deviceIdx", ge1Var.c);
        }
    }

    public static void e0(hc7 hc7Var, Activity activity, fc7 fc7Var) {
        hc7Var.getP1().b = activity;
        if (hc7Var.getP1().c) {
            return;
        }
        hc7Var.getP1().c = true;
        activity.getApplication().registerActivityLifecycleCallbacks(hc7Var);
        ic7.a.put(activity, fc7Var);
    }

    public static boolean f(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        return bundle == null ? bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == -1 : bundle2 == null ? bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == -1 : bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
    }

    public static void f0(hc7 hc7Var, String str, String[] strArr, int i) {
        if (!hc7Var.getP1().e) {
            hc7Var.getP1().i.add(new hma(str, strArr, i));
        } else {
            hc7Var.getP1().g.put(i, str);
            hc7Var.requestPermissions(strArr, i);
        }
    }

    public static float[] g(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        oyb.c("Expecting 4 plane parameters", fArr2.length == 4);
        float f = fArr[0];
        float f2 = fArr3[0];
        float f3 = fArr2[0];
        float f4 = fArr[1];
        float f5 = fArr3[1];
        float f6 = fArr2[1];
        float f7 = fArr[2];
        float f8 = fArr3[2];
        float f9 = fArr2[2];
        float f10 = ((f7 - f8) * f9) + ((f4 - f5) * f6) + ((f - f2) * f3);
        float f11 = fArr4[0] - f2;
        float f12 = fArr4[1] - f5;
        float f13 = fArr4[2] - f8;
        float f14 = f10 / ((f9 * f13) + ((f6 * f12) + (f3 * f11)));
        return new float[]{(f11 * f14) + f2, (f12 * f14) + f5, (f13 * f14) + f8, 1.0f};
    }

    public static final void g0(hu3 hu3Var, Throwable th) {
        if (th instanceof CancellationException) {
            return;
        }
        try {
            xs7.F(th);
        } catch (Throwable th2) {
            jjd.d(th, th2);
            gwf.x(hu3Var, th);
        }
    }

    public static gjd h(List list, int i, int i2) {
        oyb.c("inputWidth must be positive", i > 0);
        oyb.c("inputHeight must be positive", i2 > 0);
        gjd gjdVar = new gjd(i, i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            gjdVar = ((uw7) list.get(i3)).d(gjdVar.a, gjdVar.b);
        }
        return gjdVar;
    }

    public static void h0(hc7 hc7Var, String str) {
        int size = hc7Var.getP1().h.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (str.equals(hc7Var.getP1().h.get(hc7Var.getP1().h.keyAt(size)))) {
                hc7Var.getP1().h.removeAt(size);
            }
        }
    }

    public static x66 i(Collection collection, Boolean bool, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ge1 ge1Var = (ge1) it.next();
            jSONArray.put(String.valueOf(rf0.a(ge1Var.b)) + ge1Var.a);
        }
        jSONObject.put("participantIds", jSONArray);
        if (bool != null && bool.booleanValue()) {
            jSONObject.put("unban", true);
        }
        if (z) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("show_chat_history", true);
            jSONObject.put(ApiProtocol.PARAM_PAYLOAD, jSONObject2.toString());
        }
        return d(jSONObject, "add-participant");
    }

    public static final boolean i0(rr3 rr3Var) {
        return rr3Var.viewState != null;
    }

    public static x66 j(Set set, Set set2) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    jSONObject.put(((fx0) it.next()).name(), true);
                }
            }
            if (set2 != null) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    jSONObject.put(((fx0) it2.next()).name(), false);
                }
            }
            x66 x66VarD = d(null, "change-options");
            x66VarD.a.put("options", jSONObject);
            return x66VarD;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean j0(float[] fArr, float[] fArr2) {
        oyb.c("Expecting 4 plane parameters", fArr2.length == 4);
        return (fArr2[2] * fArr[2]) + ((fArr2[1] * fArr[1]) + (fArr2[0] * fArr[0])) <= fArr2[3];
    }

    public static x66 k(Map map, ge1 ge1Var) {
        try {
            x66 x66VarD = d(null, "change-participant-state");
            JSONObject jSONObject = x66VarD.a;
            jSONObject.put("participantState", new JSONObject().put("state", new JSONObject((Map<?, ?>) map)));
            if (ge1Var != null) {
                jSONObject.put("participantId", ge1Var.c());
            }
            return x66VarD;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static final List k0(boa boaVar) throws IOException {
        Object next;
        List arrayList = boaVar.f;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Long) next).longValue() > 0) {
                break;
            }
        }
        if (next == null) {
            List<String> list = boaVar.e;
            arrayList = new ArrayList(q23.H(list, 10));
            for (String str : list) {
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                Long lH = o0e.H(sb.toString());
                arrayList.add(Long.valueOf(lH != null ? lH.longValue() : 0L));
            }
        }
        return arrayList;
    }

    public static x66 l(ge1 ge1Var, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("participantId", ge1Var.a);
            jSONObject2.put("participantType", rf0.m(ge1Var.b));
            jSONObject2.put("deviceIdx", ge1Var.c);
            jSONObject2.put("data", jSONObject);
            return d(jSONObject2, "custom-data");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void l0(hc7 hc7Var, Activity activity) {
        if (ic7.a(activity, hc7Var.getP1().a) == hc7Var) {
            hc7Var.getP1().b = activity;
            Iterator it = o23.s0(hc7Var.getP1().j.values()).iterator();
            while (it.hasNext()) {
                ((f8) it.next()).u();
            }
        }
    }

    public static y41 m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            int iOptInt = jSONObject.optInt("deviceIdx", 0);
            if (jSONObject.has("decorativeExternalParticipantId")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("decorativeExternalParticipantId");
                if (jSONObject2 == null) {
                    return null;
                }
                String string = jSONObject2.getString("id");
                String lowerCase = jSONObject2.getString("type").toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return new y41(string, lowerCase.equals("anonym") ? 3 : !lowerCase.equals("vk") ? 1 : 2, iOptInt);
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("externalId");
            if (jSONObject3 == null) {
                return null;
            }
            String string2 = jSONObject3.getString("id");
            String lowerCase2 = jSONObject3.getString("type").toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            return new y41(string2, lowerCase2.equals("anonym") ? 3 : !lowerCase2.equals("vk") ? 1 : 2, iOptInt);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void m0(hc7 hc7Var, Activity activity) {
        if (hc7Var.getP1().b == activity) {
            Iterator it = R(hc7Var).iterator();
            while (it.hasNext()) {
                ((f8) it.next()).q(activity);
            }
        }
    }

    public static ud n(int i, int i2, int i3, int i4) {
        return new ud(ImageReader.newInstance(i, i2, i3, i4));
    }

    public static void n0(hc7 hc7Var, Activity activity) {
        if (hc7Var.getP1().b == activity) {
            Iterator it = R(hc7Var).iterator();
            while (it.hasNext()) {
                ((f8) it.next()).r(activity);
            }
        }
    }

    public static JSONObject o(ge1 ge1Var, SessionDescription sessionDescription) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        e(ge1Var, jSONObject, true);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", sessionDescription.type.canonicalForm());
        jSONObject2.put("sdp", sessionDescription.description);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("sdp", jSONObject2);
        jSONObject.put("data", jSONObject3);
        return jSONObject;
    }

    public static void o0(hc7 hc7Var, Activity activity, Bundle bundle) {
        if (hc7Var.getP1().b == activity) {
            y0(hc7Var);
            for (f8 f8Var : R(hc7Var)) {
                Bundle bundle2 = new Bundle();
                f8Var.O(bundle2);
                StringBuilder sb = new StringBuilder("LifecycleHandler.routerState");
                ViewGroup viewGroup = f8Var.i;
                sb.append(viewGroup != null ? viewGroup.getId() : 0);
                bundle.putBundle(sb.toString(), bundle2);
            }
        }
    }

    public static k88 p(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("UNMUTE")) {
            return k88.a;
        }
        if (str.equals("MUTE")) {
            return k88.b;
        }
        if (str.equals("MUTE_PERMANENT")) {
            return k88.c;
        }
        return null;
    }

    public static void p0(hc7 hc7Var, Activity activity) {
        if (hc7Var.getP1().b == activity) {
            hc7Var.getP1().f = false;
            Iterator it = R(hc7Var).iterator();
            while (it.hasNext()) {
                ((f8) it.next()).s(activity);
            }
        }
    }

    public static HashMap q(JSONObject jSONObject) {
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("muteStates");
        if (jSONObjectOptJSONObject != null) {
            map.put(j88.a, p(jSONObjectOptJSONObject.optString("AUDIO")));
            map.put(j88.b, p(jSONObjectOptJSONObject.optString("VIDEO")));
            map.put(j88.c, p(jSONObjectOptJSONObject.optString("SCREEN_SHARING")));
            map.put(j88.o, p(jSONObjectOptJSONObject.optString("MOVIE_SHARING")));
        }
        return map;
    }

    public static void q0(hc7 hc7Var, Activity activity) {
        if (hc7Var.getP1().b == activity) {
            y0(hc7Var);
            Iterator it = R(hc7Var).iterator();
            while (it.hasNext()) {
                ((f8) it.next()).t(activity);
            }
        }
    }

    public static cc9 r(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mediaSettings");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new cc9(jSONObjectOptJSONObject.optBoolean("isAudioEnabled", false), jSONObjectOptJSONObject.optBoolean("isVideoEnabled", false), jSONObjectOptJSONObject.optBoolean("isScreenSharingEnabled", false), jSONObjectOptJSONObject.optBoolean("isAnimojiEnabled", false));
    }

    public static void r0(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static JSONObject s(yfd yfdVar, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isVideoEnabled", yfdVar.a);
            jSONObject.put("isAudioEnabled", yfdVar.b);
            jSONObject.put("isScreenSharingEnabled", yfdVar.c);
            jSONObject.put("isAnimojiEnabled", yfdVar.e);
            if (z) {
                jSONObject.put("isFastScreenSharingEnabled", yfdVar.d);
            }
            if (z2) {
                jSONObject.put("isAudioSharingEnabled", yfdVar.f);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static final Boolean s0(String str, Bundle bundle) {
        String string = bundle.getString(str, null);
        if (string != null) {
            return Boolean.valueOf(Boolean.parseBoolean(string));
        }
        return null;
    }

    public static wia t(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ApiProtocol.PARAM_PEER_ID);
        if (jSONObjectOptJSONObject != null) {
            return new wia(jSONObjectOptJSONObject.getString("id"), jSONObjectOptJSONObject.optString("type", "WEB_SOCKET"));
        }
        return null;
    }

    public static final Long t0(String str, Bundle bundle) {
        String string = bundle.getString(str);
        if (string != null) {
            return Long.valueOf(Long.parseLong(string));
        }
        return null;
    }

    public static x66 u(ge1 ge1Var, boolean z) {
        try {
            x66 x66VarD = d(null, "promote-participant");
            JSONObject jSONObject = x66VarD.a;
            jSONObject.put("demote", !z);
            jSONObject.put("participantId", ge1Var.c());
            return x66VarD;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static final long[] u0(String str, Bundle bundle) {
        return bundle.containsKey(str) ? F0(str, bundle) : new long[0];
    }

    public static x66 v(ge1 ge1Var, Boolean bool, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        e(ge1Var, jSONObject, false);
        if (bool != null && bool.booleanValue()) {
            jSONObject.put("unban", true);
        }
        if (z) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("show_chat_history", true);
            jSONObject.put(ApiProtocol.PARAM_PAYLOAD, jSONObject2.toString());
        }
        return d(jSONObject, "add-participant");
    }

    public static HashSet v0(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ce6 ce6Var;
        if (!"hungup".equals(jSONObject.optString("notification")) || (jSONArrayOptJSONArray = jSONObject.optJSONArray("errors")) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            int iOptInt = jSONArrayOptJSONArray.optInt(i, Integer.MIN_VALUE);
            if (iOptInt != Integer.MIN_VALUE) {
                ce6[] ce6VarArrValues = ce6.values();
                int length = ce6VarArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        ce6Var = null;
                        break;
                    }
                    ce6Var = ce6VarArrValues[i2];
                    ce6Var.getClass();
                    if (iOptInt == 1) {
                        break;
                    }
                    i2++;
                }
                if (ce6Var != null) {
                    hashSet.add(ce6Var);
                }
            }
        }
        return hashSet;
    }

    public static x66 w(int i, Integer num, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i3, boolean z7, boolean z8, boolean z9) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("maxH264Decoders", i);
        if (num != null) {
            jSONObject.put("estimatedPerformanceIndex", num);
        }
        jSONObject.put("producerNotificationDataChannelVersion", 7);
        jSONObject.put("producerCommandDataChannelVersion", i2);
        jSONObject.put("audioMix", true);
        jSONObject.put("consumerUpdate", z);
        jSONObject.put("onDemandTracks", z2);
        jSONObject.put("singleSession", true);
        jSONObject.put("unifiedPlan", true);
        jSONObject.put("fastScreenShare", true);
        if (z3) {
            jSONObject.put("producerScreenDataChannelVersion", 1);
        }
        if (z4) {
            jSONObject.put("consumerScreenDataChannelVersion", 1);
        }
        if (z6) {
            jSONObject.put("animojiDataChannelVersion", 2);
        }
        if (z7) {
            jSONObject.put("asrDataChannelVersion", 1);
        }
        if (z8) {
            jSONObject.put("consumerFastScreenShare", true);
        }
        jSONObject.put("consumerFastScreenShareQualityOnDemand", true);
        if (z9) {
            jSONObject.put("audioShare", true);
        }
        jSONObject.put("red", z5);
        if (i3 > 0) {
            jSONObject.put("videoTracksCount", i3);
            jSONObject.put("csrcAccessible", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("capabilities", jSONObject);
        return d(jSONObject2, "allocate-consumer");
    }

    public static xm1 w0(String str) {
        String[] strArrSplit = str.split(":");
        w8f w8fVar = w8f.a;
        w8f w8fVar2 = w8fVar;
        ge1 ge1VarB = null;
        w69 w69Var = null;
        for (String str2 : strArrSplit) {
            if (str2 != null) {
                if (str2.startsWith("u") || str2.startsWith("g")) {
                    ge1VarB = ge1.b(str);
                }
                if (str2.startsWith("s")) {
                    switch (str2) {
                        case "sANIMOJI":
                            w8fVar2 = w8f.c;
                            break;
                        case "sMOVIE":
                            w8fVar2 = w8f.o;
                            break;
                        case "sCAMERA":
                            w8fVar2 = w8fVar;
                            break;
                        case "sSCREEN":
                            w8fVar2 = w8f.b;
                            break;
                        case "sSTREAM":
                            w8fVar2 = w8f.X;
                            break;
                        default:
                            throw new RuntimeException("Unknown video track type");
                    }
                }
                if (str2.startsWith("m")) {
                    w69Var = new w69(Long.parseLong(str2.substring(1)));
                }
            }
        }
        if (ge1VarB == null) {
            return null;
        }
        it4 it4Var = new it4();
        it4Var.a = ge1VarB;
        it4Var.b = w8fVar2;
        it4Var.c = w69Var;
        return it4Var.a();
    }

    public static x66 x(ge1 ge1Var, List list, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("participantId", ge1Var.c());
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((je1) it.next());
        }
        jSONObject.put("roles", jSONArray);
        jSONObject.put("revoke", z);
        return d(jSONObject, "grant-roles");
    }

    public static ge1 x0(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("video-") || str.length() == 6) {
            return null;
        }
        return ge1.b(str.substring(6));
    }

    public static x66 y(ge1 ge1Var, w2d w2dVar, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("participantId", ge1Var.c());
        if (w2dVar instanceof v2d) {
            jSONObject.put("roomId", ((v2d) w2dVar).a);
        }
        jSONObject.put("unpin", !z);
        return d(jSONObject, "pin-participant");
    }

    public static void y0(hc7 hc7Var) {
        if (hc7Var.getP1().f) {
            return;
        }
        hc7Var.getP1().f = true;
        Iterator it = R(hc7Var).iterator();
        while (it.hasNext()) {
            ((f8) it.next()).F();
        }
    }

    public static x66 z(ge1 ge1Var, IceCandidate iceCandidate) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("candidate", iceCandidate.sdp.replaceAll("(raddr|rport)\\s.+?\\s", ""));
        jSONObject.put("sdpMid", iceCandidate.sdpMid);
        jSONObject.put("sdpMLineIndex", iceCandidate.sdpMLineIndex);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("candidate", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        e(ge1Var, jSONObject3, true);
        jSONObject3.put("data", jSONObject2);
        return d(jSONObject3, "transmit-data");
    }

    public static void z0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        synchronized (c) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                uncaughtExceptionHandler = new ly1(uncaughtExceptionHandler, defaultUncaughtExceptionHandler);
            }
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
    }
}

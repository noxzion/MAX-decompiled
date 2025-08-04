package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseBooleanArray;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.video.internal.encoder.EncodeException;
import androidx.core.graphics.drawable.IconCompat;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class b0d implements pg6, uvf, lta, ix4, vvc, nn1 {
    public static b0d Y;
    public static final zia Z = new zia();
    public Object X;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object o;

    public /* synthetic */ b0d(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.a = i;
        this.X = obj;
        this.b = obj2;
        this.c = obj3;
        this.o = obj4;
    }

    public static synchronized b0d t() {
        try {
            if (Y == null) {
                Y = new b0d(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Y;
    }

    public static void z(long j, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    public gj0 A(List list) {
        ArrayList arrayListO = o(list);
        if (arrayListO.size() < 2) {
            return (gj0) gwf.s(arrayListO, null);
        }
        Collections.sort(arrayListO, new yz(3));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((gj0) arrayListO.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayListO.size()) {
                break;
            }
            gj0 gj0Var = (gj0) arrayListO.get(i3);
            if (i2 == gj0Var.c) {
                arrayList.add(new Pair(gj0Var.b, Integer.valueOf(gj0Var.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (gj0) arrayListO.get(0);
            }
        }
        HashMap map = (HashMap) this.o;
        gj0 gj0Var2 = (gj0) map.get(arrayList);
        if (gj0Var2 == null) {
            List listSubList = arrayListO.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < listSubList.size(); i5++) {
                i4 += ((gj0) listSubList.get(i5)).d;
            }
            int iNextInt = ((Random) this.X).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i >= listSubList.size()) {
                    gj0Var2 = (gj0) gwf.t(listSubList);
                    break;
                }
                gj0 gj0Var3 = (gj0) listSubList.get(i);
                i6 += gj0Var3.d;
                if (iNextInt < i6) {
                    gj0Var2 = gj0Var3;
                    break;
                }
                i++;
            }
            map.put(arrayList, gj0Var2);
        }
        return gj0Var2;
    }

    @Override // defpackage.uvf
    public void a(TotalCaptureResult totalCaptureResult) {
        if (((sn1) this.o) != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = (Rect) this.X;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            ((sn1) this.o).b(null);
            this.o = null;
            this.X = null;
        }
    }

    @Override // defpackage.uvf
    public float b() {
        Float f = (Float) ((et1) this.b).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f != null && f.floatValue() >= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // defpackage.uvf
    public float c() {
        return 1.0f;
    }

    @Override // defpackage.lta
    public pj5 d(long j) {
        Object next;
        Iterator it = ((Set) ((AtomicReference) ((j54) this.b).X).get()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((zta) next).a == j) {
                break;
            }
        }
        zta ztaVar = (zta) next;
        fw4 fw4Var = fw4.a;
        if (ztaVar == null) {
            return fw4Var;
        }
        int iOrdinal = ztaVar.b.ordinal();
        if (iOrdinal == 0) {
            return ((lta) this.c).d(j);
        }
        if (iOrdinal != 1) {
            return fw4Var;
        }
        return ez3.P(new ik5(((ap3) ((t97) this.o).getValue()).c(((lqc) ((f03) ((t97) this.X).getValue())).s() ^ j), 2), new xta(j, null));
    }

    @Override // defpackage.uvf
    public void e(mv4 mv4Var) {
        Rect rect = (Rect) this.c;
        if (rect != null) {
            mv4Var.P(CaptureRequest.SCALER_CROP_REGION, rect);
        }
    }

    @Override // defpackage.uvf
    public Rect f() {
        Rect rect = (Rect) this.c;
        if (rect != null) {
            return rect;
        }
        Rect rect2 = (Rect) ((et1) this.b).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect2.getClass();
        return rect2;
    }

    @Override // defpackage.ix4
    public void g(EncodeException encodeException) {
        if (((y5c) this.X).W == null) {
            ((rf3) this.c).accept(encodeException);
        }
    }

    @Override // defpackage.uvf
    public void h(float f, sn1 sn1Var) {
        ((Rect) ((et1) this.b).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)).getClass();
        float fWidth = r0.width() / f;
        float fHeight = r0.height() / f;
        float fWidth2 = (r0.width() - fWidth) / 2.0f;
        float fHeight2 = (r0.height() - fHeight) / 2.0f;
        this.c = new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
        sn1 sn1Var2 = (sn1) this.o;
        if (sn1Var2 != null) {
            sn1Var2.d(new CameraControl$OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.X = (Rect) this.c;
        this.o = sn1Var;
    }

    @Override // defpackage.ix4
    public void i() {
        ((sn1) this.b).b(null);
    }

    @Override // defpackage.nn1
    public void j(y0c y0cVar, xbc xbcVar) {
        gbe gbeVar = (gbe) this.X;
        afc afcVar = (afc) this.c;
        ((sw9) this.b).e = SystemClock.elapsedRealtime();
        f1c f1cVar = xbcVar.Z;
        try {
            try {
                try {
                    if (xbcVar.m()) {
                        long jN = f1cVar.n();
                        if (jN < 0) {
                            jN = 0;
                        }
                        afcVar.C(f1cVar.m(), (int) jN);
                        f1cVar.close();
                        return;
                    }
                    bd bdVarB = ((o2a) vl.b()).b();
                    int i = xbcVar.o;
                    if (!bdVarB.a().c()) {
                        bdVarB.g("HTTP_ERROR", String.valueOf(i));
                    }
                    IOException iOException = new IOException("Unexpected HTTP code " + xbcVar);
                    gbeVar.getClass();
                    if (y0cVar.B0) {
                        ((rh9) afcVar.b).getClass();
                        zb5 zb5Var = (zb5) afcVar.a;
                        zb5Var.a().k(zb5Var.b, "NetworkFetchProducer");
                        zb5Var.a.c();
                    } else {
                        afcVar.B(iOException);
                    }
                    if (f1cVar != null) {
                        try {
                            f1cVar.close();
                        } catch (Exception e) {
                            m75.k(e);
                        }
                    }
                } catch (Throwable th) {
                    if (f1cVar != null) {
                        try {
                            f1cVar.close();
                        } catch (Exception e2) {
                            m75.k(e2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                gbeVar.getClass();
                if (y0cVar.B0) {
                    ((rh9) afcVar.b).getClass();
                    zb5 zb5Var2 = (zb5) afcVar.a;
                    zb5Var2.a().k(zb5Var2.b, "NetworkFetchProducer");
                    zb5Var2.a.c();
                } else {
                    afcVar.B(e3);
                }
                if (f1cVar != null) {
                    f1cVar.close();
                }
            }
        } catch (Exception e4) {
            m75.k(e4);
        }
    }

    @Override // defpackage.pg6
    public og6 k() {
        i22 i22VarB = ((t52) this.o).B(((i22) this.b).a);
        if (i22VarB != null) {
            this.b = i22VarB;
        }
        return new ab2(this, t52.H(((i22) this.b).b, (Set) this.X));
    }

    @Override // defpackage.uvf
    public void l() {
        this.X = null;
        this.c = null;
        sn1 sn1Var = (sn1) this.o;
        if (sn1Var != null) {
            sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
            this.o = null;
        }
    }

    @Override // defpackage.ix4
    public void m(xw4 xw4Var) throws Exception {
        y5c y5cVar = (y5c) this.X;
        if (y5cVar.f0 == 3) {
            xw4Var.close();
            throw new AssertionError("Audio is not enabled but audio encoded data is being produced.");
        }
        MediaMuxer mediaMuxer = y5cVar.C;
        na0 na0Var = (na0) this.o;
        if (mediaMuxer == null) {
            if (!y5cVar.r) {
                y5cVar.V.f(new zr0(xw4Var));
                if (y5cVar.U != null) {
                    y5cVar.C(na0Var);
                }
            }
            xw4Var.close();
            return;
        }
        try {
            y5cVar.J(xw4Var, na0Var);
            xw4Var.close();
        } catch (Throwable th) {
            try {
                xw4Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void n(gn9 gn9Var) {
        IconCompat iconCompatA = gn9Var.a();
        Notification.Action.Builder builderA = po9.a(iconCompatA != null ? zn6.d(iconCompatA, null) : null, gn9Var.i, gn9Var.j);
        u8c[] u8cVarArr = gn9Var.c;
        if (u8cVarArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[u8cVarArr.length];
            for (int i = 0; i < u8cVarArr.length; i++) {
                remoteInputArr[i] = u8c.a(u8cVarArr[i]);
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                no9.c(builderA, remoteInput);
            }
        }
        Bundle bundle = gn9Var.a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z = gn9Var.d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        int i2 = Build.VERSION.SDK_INT;
        qo9.a(builderA, z);
        int i3 = gn9Var.f;
        bundle2.putInt("android.support.action.semanticAction", i3);
        so9.b(builderA, i3);
        to9.c(builderA, gn9Var.g);
        if (i2 >= 31) {
            uo9.a(builderA, gn9Var.k);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", gn9Var.e);
        no9.b(builderA, bundle2);
        no9.a((Notification.Builder) this.c, no9.d(builderA));
    }

    public ArrayList o(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.b;
        z(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.c;
        z(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            gj0 gj0Var = (gj0) list.get(i);
            if (!map.containsKey(gj0Var.b) && !map2.containsKey(Integer.valueOf(gj0Var.c))) {
                arrayList.add(gj0Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.ix4
    public void p(r34 r34Var) {
        ((y5c) this.X).I = r34Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map q(org.json.JSONObject r11) {
        /*
            r10 = this;
            java.lang.String r0 = "featuresPerRole"
            org.json.JSONObject r11 = r11.optJSONObject(r0)
            if (r11 != 0) goto Lb
            iw4 r10 = defpackage.iw4.a
            return r10
        Lb:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r1 = r11.keys()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La7
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r10.o
            jk9 r3 = (defpackage.jk9) r3
            r3.getClass()
            e51 r3 = defpackage.jk9.p(r2)
            if (r3 != 0) goto L3d
            java.lang.String r3 = "warning: unknown feature: "
            java.lang.String r2 = r3.concat(r2)
            java.lang.String r3 = "CallFeatureNotificationHandler"
            java.lang.Object r4 = r10.c
            xwb r4 = (defpackage.xwb) r4
            r4.log(r3, r2)
            goto L14
        L3d:
            org.json.JSONArray r2 = r11.optJSONArray(r2)
            if (r2 != 0) goto L46
            qw4 r2 = defpackage.qw4.a
            goto La2
        L46:
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            int r5 = r2.length()
            r6 = 0
        L50:
            if (r6 >= r5) goto La1
            java.lang.String r7 = r2.optString(r6)
            if (r7 != 0) goto L59
            goto L9e
        L59:
            java.lang.Object r8 = r10.X
            dr9 r8 = (defpackage.dr9) r8
            r8.getClass()
            int r8 = r7.hashCode()
            r9 = -1290540065(0xffffffffb313ebdf, float:-3.4440628E-8)
            if (r8 == r9) goto L8c
            r9 = 62130991(0x3b40b2f, float:1.0582017E-36)
            if (r8 == r9) goto L80
            r9 = 1746537484(0x681a0c0c, float:2.9098667E24)
            if (r8 == r9) goto L74
            goto L94
        L74:
            java.lang.String r8 = "CREATOR"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L7d
            goto L94
        L7d:
            je1 r7 = defpackage.je1.a
            goto L98
        L80:
            java.lang.String r8 = "ADMIN"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L89
            goto L94
        L89:
            je1 r7 = defpackage.je1.b
            goto L98
        L8c:
            java.lang.String r8 = "SPEAKER"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L96
        L94:
            r7 = 0
            goto L98
        L96:
            je1 r7 = defpackage.je1.c
        L98:
            if (r7 != 0) goto L9b
            goto L9e
        L9b:
            r4.add(r7)
        L9e:
            int r6 = r6 + 1
            goto L50
        La1:
            r2 = r4
        La2:
            r0.put(r3, r2)
            goto L14
        La7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0d.q(org.json.JSONObject):java.util.Map");
    }

    @Override // defpackage.nn1
    public void r(y0c y0cVar, IOException iOException) {
        bd bdVarB = ((o2a) vl.b()).b();
        if (!bdVarB.a().c()) {
            bdVarB.g("HTTP_ERROR", iOException.getClass().getSimpleName());
        }
        if (iOException.getMessage() == null || iOException.getMessage().toLowerCase().equals("canceled")) {
            udd.u("OkHttpNetworkFetchProducer", iOException, "onFailure for request %s", (lac) this.o);
        }
        gbe gbeVar = (gbe) this.X;
        afc afcVar = (afc) this.c;
        gbeVar.getClass();
        if (!y0cVar.B0) {
            afcVar.B(iOException);
            return;
        }
        ((rh9) afcVar.b).getClass();
        zb5 zb5Var = (zb5) afcVar.a;
        zb5Var.a().k(zb5Var.b, "NetworkFetchProducer");
        zb5Var.a.c();
    }

    public q1f s(n10 n10Var, o10 o10Var, String str) {
        Uri uri;
        String str2 = o10Var.r;
        Uri uriX = at7.x(str2);
        Uri uriX2 = at7.x(n10Var.d);
        t97 t97Var = (t97) this.c;
        Uri uriC = ((r10) ((wz) t97Var.getValue())).c(o10Var, false);
        if (uriX2 == null && str2 != null) {
            uri = uriX;
        } else if (uriX2 != null) {
            uri = uriX2;
        } else if (uriC != null) {
            uri = uriC;
        } else {
            uriX = null;
            uri = uriX;
        }
        r7e r7eVar = (r7e) this.X;
        jg8 jg8Var = (jg8) this.b;
        int i = n10Var.f;
        int i2 = n10Var.e;
        long j = n10Var.c;
        g10 g10Var = o10Var.n;
        if (uri != null) {
            int iIntValue = ((Number) r7eVar.getValue()).intValue();
            int i3 = zp4.o;
            long jQ = mt0.Q(j, eq4.MILLISECONDS);
            Uri uriC2 = ((r10) ((wz) t97Var.getValue())).c(o10Var, false);
            hbc hbcVarT = jg8Var.t(i2, i, true);
            return new q1f(n10Var.a, uri, n10Var.e, n10Var.f, iIntValue, jQ, str, uriC2, hbcVarT, g10Var);
        }
        q1f q1fVar = q1f.k;
        int iIntValue2 = ((Number) r7eVar.getValue()).intValue();
        int i4 = zp4.o;
        long jQ2 = mt0.Q(j, eq4.MILLISECONDS);
        hbc hbcVarT2 = jg8Var.t(i2, i, true);
        return new q1f(n10Var.a, q1fVar.b, n10Var.e, n10Var.f, iIntValue2, jQ2, str, uriC, hbcVarT2, g10Var);
    }

    public String toString() {
        switch (this.a) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return "Pack{incomingAudio=" + ((List) this.b) + ", incomingVideo=" + ((List) this.c) + ", outgoingAudio=" + ((List) this.o) + ", outgoingVideo=" + ((List) this.X) + '}';
            default:
                return super.toString();
        }
    }

    public void u(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("feedback");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    ((xhd) this.c).getClass();
                    arrayList.add(xhd.j(jSONObject2));
                }
            }
            ((jk9) this.o).getClass();
            ((nb5) this.X).onFeedback(new k51(jk9.q(jSONObject), arrayList));
        } catch (JSONException e) {
            ((xwb) this.b).logException("FeedbackNotificationHandler", "Can't parse feedback", e);
        }
    }

    public boolean v(Context context) {
        if (((Boolean) this.o) == null) {
            this.o = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        ((Boolean) this.c).booleanValue();
        return ((Boolean) this.o).booleanValue();
    }

    public boolean w(Context context) {
        if (((Boolean) this.c) == null) {
            this.c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        ((Boolean) this.c).booleanValue();
        return ((Boolean) this.c).booleanValue();
    }

    public void x(JSONObject jSONObject) {
        xwb xwbVar = (xwb) this.c;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("features");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArray.getString(i);
                ((jk9) this.o).getClass();
                e51 e51VarP = jk9.p(string);
                if (e51VarP != null) {
                    linkedHashSet.add(e51VarP);
                } else {
                    xwbVar.log("CallFeatureNotificationHandler", "warning: unknown feature: ".concat(string));
                }
            }
            ((i26) this.b).invoke(g41.B0, new h51(linkedHashSet));
        } catch (JSONException e) {
            xwbVar.logException("CallFeatureNotificationHandler", "feature set changed notification parsing error", e);
        }
    }

    public void y(JSONObject jSONObject) {
        try {
            ((i26) this.b).invoke(g41.C0, new i51(q(jSONObject)));
        } catch (JSONException e) {
            ((xwb) this.c).logException("CallFeatureNotificationHandler", "features per role changed notification parsing error", e);
        }
    }

    public /* synthetic */ b0d(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
        this.X = obj4;
    }

    public b0d(gvf gvfVar) {
        this.a = 2;
        this.X = new CopyOnWriteArrayList();
        this.o = gvfVar;
    }

    public b0d(Context context, t97 t97Var, t97 t97Var2, jg8 jg8Var) {
        this.a = 16;
        this.b = jg8Var;
        this.c = t97Var2;
        this.o = new r7e(new nd(t97Var, context, 3));
        this.X = new r7e(new q6e(7, this));
    }

    public b0d(et1 et1Var) {
        this.a = 7;
        this.c = null;
        this.X = null;
        this.b = et1Var;
    }

    public b0d(ou3 ou3Var, pae paeVar, List list) {
        this.a = 9;
        this.b = ou3Var;
        this.c = paeVar;
        this.o = list;
        this.X = xs7.a(0, 0, 7);
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ez3.V(((q57) it.next()).b()));
        }
        int i = am5.a;
        ez3.N(ez3.J(new ck5(new q02(arrayList, bw4.a, -2, 1, 1), new j57(this, null), 5), ((n3a) ((pae) this.c)).b()), (ou3) this.b);
    }

    public b0d(un9 un9Var) {
        int i;
        Bundle bundle;
        Bundle[] bundleArr;
        ArrayList arrayList;
        gn9 gn9VarP;
        b0d b0dVar = this;
        b0dVar.a = 10;
        new ArrayList();
        b0dVar.X = new Bundle();
        b0dVar.o = un9Var;
        Context context = un9Var.a;
        b0dVar.b = context;
        Notification.Builder builderA = ro9.a(context, un9Var.z);
        b0dVar.c = builderA;
        Notification notification = un9Var.F;
        Bundle[] bundleArr2 = null;
        int i2 = 2;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(un9Var.e).setContentText(un9Var.f).setContentInfo(null).setContentIntent(un9Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(un9Var.h, (notification.flags & 128) != 0).setNumber(un9Var.j).setProgress(un9Var.o, un9Var.p, un9Var.q);
        IconCompat iconCompat = un9Var.i;
        po9.b(builderA, iconCompat == null ? null : zn6.d(iconCompat, context));
        builderA.setSubText(null).setUsesChronometer(un9Var.m).setPriority(un9Var.k);
        io9 io9Var = un9Var.n;
        if (io9Var instanceof zn9) {
            zn9 zn9Var = (zn9) io9Var;
            int i3 = xnb.ic_call_decline;
            PendingIntent pendingIntent = zn9Var.h;
            if (pendingIntent == null) {
                gn9VarP = zn9Var.p(i3, rtb.call_notification_hang_up_action, fmb.call_notification_decline_color, zn9Var.i);
            } else {
                gn9VarP = zn9Var.p(i3, rtb.call_notification_decline_action, fmb.call_notification_decline_color, pendingIntent);
            }
            int i4 = xnb.ic_call_answer;
            PendingIntent pendingIntent2 = zn9Var.g;
            gn9 gn9VarP2 = pendingIntent2 == null ? null : zn9Var.p(i4, rtb.call_notification_answer_action, fmb.call_notification_answer_color, pendingIntent2);
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(gn9VarP);
            ArrayList arrayList3 = ((un9) zn9Var.b).b;
            if (arrayList3 != null) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    gn9 gn9Var = (gn9) it.next();
                    if (gn9Var.g) {
                        arrayList2.add(gn9Var);
                    } else if (!gn9Var.a.getBoolean("key_action_priority") && i2 > 1) {
                        arrayList2.add(gn9Var);
                        i2--;
                    }
                    if (gn9VarP2 != null && i2 == 1) {
                        arrayList2.add(gn9VarP2);
                        i2--;
                    }
                }
            }
            if (gn9VarP2 != null && i2 >= 1) {
                arrayList2.add(gn9VarP2);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                b0dVar.n((gn9) it2.next());
            }
        } else {
            Iterator it3 = un9Var.b.iterator();
            while (it3.hasNext()) {
                b0dVar.n((gn9) it3.next());
            }
        }
        Bundle bundle2 = un9Var.w;
        if (bundle2 != null) {
            ((Bundle) b0dVar.X).putAll(bundle2);
        }
        ((Notification.Builder) b0dVar.c).setShowWhen(un9Var.l);
        no9.i((Notification.Builder) b0dVar.c, un9Var.u);
        no9.g((Notification.Builder) b0dVar.c, un9Var.r);
        no9.j((Notification.Builder) b0dVar.c, un9Var.t);
        no9.h((Notification.Builder) b0dVar.c, un9Var.s);
        oo9.b((Notification.Builder) b0dVar.c, un9Var.v);
        oo9.c((Notification.Builder) b0dVar.c, un9Var.x);
        oo9.f((Notification.Builder) b0dVar.c, un9Var.y);
        oo9.d((Notification.Builder) b0dVar.c, null);
        oo9.e((Notification.Builder) b0dVar.c, notification.sound, notification.audioAttributes);
        ArrayList arrayList4 = un9Var.G;
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                oo9.a((Notification.Builder) b0dVar.c, (String) it4.next());
            }
        }
        ArrayList arrayList5 = un9Var.d;
        if (arrayList5.size() > 0) {
            if (un9Var.w == null) {
                un9Var.w = new Bundle();
            }
            Bundle bundle3 = un9Var.w.getBundle("android.car.EXTENSIONS");
            bundle3 = bundle3 == null ? new Bundle() : bundle3;
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            int i5 = 0;
            while (i5 < arrayList5.size()) {
                String string = Integer.toString(i5);
                gn9 gn9Var2 = (gn9) arrayList5.get(i5);
                Bundle bundle6 = new Bundle();
                IconCompat iconCompatA = gn9Var2.a();
                bundle6.putInt("icon", iconCompatA != null ? iconCompatA.e() : 0);
                bundle6.putCharSequence("title", gn9Var2.i);
                bundle6.putParcelable("actionIntent", gn9Var2.j);
                Bundle bundle7 = gn9Var2.a;
                if (bundle7 != null) {
                    bundle = new Bundle(bundle7);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", gn9Var2.d);
                bundle6.putBundle("extras", bundle);
                u8c[] u8cVarArr = gn9Var2.c;
                if (u8cVarArr == null) {
                    arrayList = arrayList5;
                    bundleArr = bundleArr2;
                } else {
                    bundleArr = new Bundle[u8cVarArr.length];
                    int i6 = 0;
                    while (i6 < u8cVarArr.length) {
                        u8c u8cVar = u8cVarArr[i6];
                        ArrayList arrayList6 = arrayList5;
                        Bundle bundle8 = new Bundle();
                        u8c[] u8cVarArr2 = u8cVarArr;
                        bundle8.putString("resultKey", u8cVar.a);
                        bundle8.putCharSequence("label", u8cVar.b);
                        bundle8.putCharSequenceArray("choices", u8cVar.c);
                        bundle8.putBoolean("allowFreeFormInput", u8cVar.d);
                        bundle8.putBundle("extras", u8cVar.f);
                        Set set = u8cVar.g;
                        if (set != null && !set.isEmpty()) {
                            ArrayList<String> arrayList7 = new ArrayList<>(set.size());
                            Iterator it5 = set.iterator();
                            while (it5.hasNext()) {
                                arrayList7.add((String) it5.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList7);
                        }
                        bundleArr[i6] = bundle8;
                        i6++;
                        arrayList5 = arrayList6;
                        u8cVarArr = u8cVarArr2;
                    }
                    arrayList = arrayList5;
                }
                bundle6.putParcelableArray("remoteInputs", bundleArr);
                bundle6.putBoolean("showsUserInterface", gn9Var2.e);
                bundle6.putInt("semanticAction", gn9Var2.f);
                bundle5.putBundle(string, bundle6);
                i5++;
                bundleArr2 = null;
                arrayList5 = arrayList;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (un9Var.w == null) {
                un9Var.w = new Bundle();
            }
            un9Var.w.putBundle("android.car.EXTENSIONS", bundle3);
            b0dVar = this;
            ((Bundle) b0dVar.X).putBundle("android.car.EXTENSIONS", bundle4);
        }
        ((Notification.Builder) b0dVar.c).setExtras(un9Var.w);
        qo9.e((Notification.Builder) b0dVar.c, null);
        ro9.b((Notification.Builder) b0dVar.c, un9Var.A);
        ro9.e((Notification.Builder) b0dVar.c, null);
        ro9.f((Notification.Builder) b0dVar.c, un9Var.B);
        ro9.g((Notification.Builder) b0dVar.c, 0L);
        ro9.d((Notification.Builder) b0dVar.c, un9Var.C);
        if (!TextUtils.isEmpty(un9Var.z)) {
            ((Notification.Builder) b0dVar.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it6 = un9Var.c.iterator();
        while (it6.hasNext()) {
            wna wnaVar = (wna) it6.next();
            Notification.Builder builder = (Notification.Builder) b0dVar.c;
            wnaVar.getClass();
            so9.a(builder, vna.b(wnaVar));
        }
        int i7 = Build.VERSION.SDK_INT;
        to9.a((Notification.Builder) b0dVar.c, un9Var.E);
        to9.b((Notification.Builder) b0dVar.c, null);
        if (i7 < 31 || (i = un9Var.D) == 0) {
            return;
        }
        uo9.b((Notification.Builder) b0dVar.c, i);
    }

    public b0d(int i) {
        this.a = i;
        switch (i) {
            case 3:
                Random random = new Random();
                this.o = new HashMap();
                this.X = random;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 6:
                break;
            default:
                this.b = null;
                this.c = null;
                this.o = null;
                this.X = new ArrayDeque();
                break;
        }
    }

    public b0d(ArrayList arrayList, List list) {
        this.a = 1;
        this.b = arrayList;
        this.o = new SparseBooleanArray();
        this.c = new yr(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        aja ajaVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            aja ajaVar2 = (aja) arrayList.get(i2);
            int i3 = ajaVar2.e;
            if (i3 > i) {
                ajaVar = ajaVar2;
                i = i3;
            }
        }
        this.X = ajaVar;
    }
}

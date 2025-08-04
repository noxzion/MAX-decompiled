package defpackage;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.view.ContentInfo;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import android.widget.FrameLayout;
import androidx.camera.core.ImageCaptureException;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.dash.DashManifestStaleException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import androidx.recyclerview.widget.RecyclerView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import org.apache.http.util.LangUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.android.widgets.quickcamera.CameraExceptionImpl;
import ru.ok.tamtam.android.widgets.quickcamera.CameraxCameraApiView;

/* loaded from: classes2.dex */
public final class lv1 implements ew6, j39, e01, ma, q55, of3, wp3, dj7, gl8, iyc, p0c {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ lv1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [iw4] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.HashMap] */
    public static ie1 h(ge1 ge1Var, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        ?? map;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("participantState");
        ie1 ie1Var = new ie1(ge1Var);
        HashMap map2 = ie1Var.a;
        if (jSONObjectOptJSONObject2 == null) {
            map2.put("hand", new he1("0", 0L));
        } else {
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("state");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("stateUpdateTs")) == null) {
                return null;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
            if (itKeys.hasNext()) {
                map = new HashMap(jSONObjectOptJSONObject3.length());
                do {
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject3.optString(next));
                } while (itKeys.hasNext());
            } else {
                map = iw4.a;
            }
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            if (itKeys2.hasNext()) {
                do {
                    String next2 = itKeys2.next();
                    String str = (String) map.get(next2);
                    if (str != null) {
                        map2.put(next2, new he1(str, jSONObjectOptJSONObject.optLong(next2)));
                    }
                } while (itKeys2.hasNext());
            }
        }
        return ie1Var;
    }

    public static lv1 q(ia3 ia3Var) {
        lv1 lv1Var = new lv1(8);
        ia3Var.b(new j9(lv1Var, 15, ia3Var));
        return lv1Var;
    }

    public void A(boolean z) {
        k77[] k77VarArr = CallBottomPanelWidget.w0;
        taf.o(((CallBottomPanelWidget) this.b).m0().c.Q0, new rh1(z));
    }

    public void B() {
        rr3 rr3Var = (rr3) this.b;
        if (rr3Var.isDetachFrozen) {
            return;
        }
        rr3Var.detach(rr3Var.view, false, false);
    }

    public List C(JSONObject jSONObject) {
        try {
            return n(jSONObject.getJSONArray("participants"));
        } catch (JSONException e) {
            ((xwb) this.b).logException("ParticipantStateParser", "Can't parse state from participantList " + jSONObject, e);
            return hw4.a;
        }
    }

    public ie1 D(JSONObject jSONObject) {
        try {
            ge1 ge1VarJ = x87.J(jSONObject);
            if (ge1VarJ.a == 0) {
                ge1VarJ = x87.K(jSONObject);
            }
            return h(ge1VarJ, jSONObject);
        } catch (JSONException e) {
            ((xwb) this.b).logException("ParticipantStateParser", "Can't parse state from " + jSONObject, e);
            return null;
        }
    }

    @Override // defpackage.dj7
    public void E(gj7 gj7Var, long j, long j2) {
        nja njaVar = (nja) gj7Var;
        uy3 uy3Var = (uy3) this.b;
        uy3Var.getClass();
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        uy3Var.m.getClass();
        uy3Var.q.z(yi7Var, njaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        ey3 ey3Var = (ey3) njaVar.Y;
        ey3 ey3Var2 = uy3Var.H;
        int size = ey3Var2 == null ? 0 : ey3Var2.m.size();
        long j4 = ey3Var.b(0).b;
        int i = 0;
        while (i < size && uy3Var.H.b(i).b < j4) {
            i++;
        }
        if (ey3Var.d) {
            if (size - i > ey3Var.m.size()) {
                ez3.j0("Loaded out of sync manifest");
            } else {
                long j5 = uy3Var.N;
                if (j5 == -9223372036854775807L || ey3Var.h * 1000 > j5) {
                    uy3Var.M = 0;
                } else {
                    ez3.j0("Loaded stale dynamic manifest: " + ey3Var.h + ", " + uy3Var.N);
                }
            }
            int i2 = uy3Var.M;
            uy3Var.M = i2 + 1;
            if (i2 < uy3Var.m.k(njaVar.c)) {
                uy3Var.D.postDelayed(uy3Var.v, Math.min((uy3Var.M - 1) * 1000, 5000));
                return;
            } else {
                uy3Var.C = new DashManifestStaleException();
                return;
            }
        }
        uy3Var.H = ey3Var;
        uy3Var.I = ey3Var.d & uy3Var.I;
        uy3Var.J = j - j2;
        uy3Var.K = j;
        uy3Var.O += i;
        synchronized (uy3Var.t) {
            try {
                if (njaVar.b.a == uy3Var.F) {
                    Uri uri2 = uy3Var.H.k;
                    if (uri2 == null) {
                        uri2 = njaVar.o.c;
                    }
                    uy3Var.F = uri2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ey3 ey3Var3 = uy3Var.H;
        if (!ey3Var3.d || uy3Var.L != -9223372036854775807L) {
            uy3Var.y(true);
            return;
        }
        k64 k64Var = ey3Var3.i;
        if (k64Var == null) {
            uy3Var.v();
            return;
        }
        String str = k64Var.b;
        if (oze.a(str, "urn:mpeg:dash:utc:direct:2014") || oze.a(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                uy3Var.L = oze.V(k64Var.c) - uy3Var.K;
                uy3Var.y(true);
                return;
            } catch (ParserException e) {
                uy3Var.x(e);
                return;
            }
        }
        if (oze.a(str, "urn:mpeg:dash:utc:http-iso:2014") || oze.a(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            nja njaVar2 = new nja(uy3Var.z, Uri.parse(k64Var.c), 5, new sy3());
            uy3Var.q.F(new yi7(njaVar2.a, njaVar2.b, uy3Var.A.F(njaVar2, new e3(uy3Var), 1)), njaVar2.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else if (oze.a(str, "urn:mpeg:dash:utc:http-xsdate:2014") || oze.a(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            nja njaVar3 = new nja(uy3Var.z, Uri.parse(k64Var.c), 5, new y76(9));
            uy3Var.q.F(new yi7(njaVar3.a, njaVar3.b, uy3Var.A.F(njaVar3, new e3(uy3Var), 1)), njaVar3.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else if (oze.a(str, "urn:mpeg:dash:utc:ntp:2014") || oze.a(str, "urn:mpeg:dash:utc:ntp:2012")) {
            uy3Var.v();
        } else {
            uy3Var.x(new IOException("Unsupported UTC timing scheme"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(defpackage.b7c r8, defpackage.ms r9, defpackage.ms r10) {
        /*
            r7 = this;
            java.lang.Object r7 = r7.b
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            r7.getClass()
            r0 = 0
            r8.v(r0)
            k6c r0 = r7.e1
            r1 = r0
            w84 r1 = (defpackage.w84) r1
            if (r9 == 0) goto L2b
            r1.getClass()
            int r3 = r9.b
            int r5 = r10.b
            if (r3 != r5) goto L21
            int r0 = r9.c
            int r2 = r10.c
            if (r0 == r2) goto L2b
        L21:
            int r4 = r9.c
            int r6 = r10.c
            r2 = r8
            boolean r8 = r1.g(r2, r3, r4, r5, r6)
            goto L3a
        L2b:
            r1.m(r8)
            android.view.View r9 = r8.a
            r10 = 0
            r9.setAlpha(r10)
            java.util.ArrayList r9 = r1.i
            r9.add(r8)
            r8 = 1
        L3a:
            if (r8 == 0) goto L3f
            r7.i0()
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.F(b7c, ms, ms):void");
    }

    public void G(b7c b7cVar, ms msVar, ms msVar2) {
        boolean zG;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.c.k(b7cVar);
        recyclerView.i(b7cVar);
        b7cVar.v(false);
        w84 w84Var = (w84) recyclerView.e1;
        w84Var.getClass();
        int i = msVar.b;
        int i2 = msVar.c;
        View view = b7cVar.a;
        int left = msVar2 == null ? view.getLeft() : msVar2.b;
        int top = msVar2 == null ? view.getTop() : msVar2.c;
        if (b7cVar.p() || (i == left && i2 == top)) {
            w84Var.m(b7cVar);
            w84Var.h.add(b7cVar);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = w84Var.g(b7cVar, i, i2, left, top);
        }
        if (zG) {
            recyclerView.i0();
        }
    }

    public void H() {
        ((InputContentInfo) this.b).requestPermission();
    }

    @Override // defpackage.n0c
    public Object T0(Object obj, k77 k77Var) {
        Object obj2 = this.b;
        if (obj2 != null) {
            return obj2;
        }
        throw new IllegalStateException("Property " + k77Var.getName() + " should be initialized before get.");
    }

    @Override // defpackage.dj7
    public sz0 U(gj7 gj7Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        nja njaVar = (nja) gj7Var;
        uy3 uy3Var = (uy3) this.b;
        uy3Var.getClass();
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        uy3Var.m.getClass();
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException)) {
            jMin = -9223372036854775807L;
            break;
        }
        int i2 = DataSourceException.b;
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).a == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
        }
        jMin = Math.min((i - 1) * 1000, 5000);
        sz0 sz0Var = jMin == -9223372036854775807L ? ul7.Y : new sz0(jMin, 0, 5, false);
        uy3Var.q.C(yi7Var, njaVar.c, iOException, !sz0Var.a());
        return sz0Var;
    }

    @Override // defpackage.wp3
    public ClipData a() {
        return ((ContentInfo) this.b).getClip();
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 9:
                List list = (List) obj;
                b92 b92Var = (b92) this.b;
                g37 g37Var = b92Var.M0;
                if (g37Var != null) {
                    g37Var.cancel(null);
                }
                b92Var.N0.set(true);
                b92Var.M0 = xs7.E(b92Var.Z, (ju3) b92Var.b.getValue(), null, new p82(list, b92Var, null), 2);
                break;
            case 20:
                udd.s(((nd7) this.b).Z, "failed to store sticker set", (Throwable) obj);
                break;
            default:
                udd.s(((r0d) this.b).X, "onServiceNotAvailable", (Throwable) obj);
                break;
        }
    }

    @Override // defpackage.j39
    public InputStream b(String str) {
        try {
            return ((AssetManager) this.b).open(str.substring(1));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // defpackage.wp3
    public Uri d() {
        return ((ContentInfo) this.b).getLinkUri();
    }

    @Override // defpackage.ma
    public void e(le1 le1Var, boolean z) {
        k77[] k77VarArr = CallOpponentsListWidget.L0;
        ((py0) ((vx0) ((CallOpponentsListWidget) this.b).p0().w0.getValue())).c(le1Var, z);
    }

    @Override // defpackage.ew6
    public hq2 f() {
        List<g49> list = (List) ((AtomicReference) ((h49) ((s5a) this.b).b.getValue()).c).get();
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        for (g49 g49Var : list) {
            String str = g49Var.r;
            arrayList.add(new pi2(g49Var.a, str != null ? Uri.parse(str) : null, g49Var.b, g49Var.c, g49Var.t, g49Var.f, null, g49Var.g, false, g49Var.u, g49Var.h, (oi2) oi2.Z.get(g49Var.i), g49Var.j, g49Var.k, g49Var.l, g49Var.m, g49Var.n, null, g49Var.p, g49Var.q, true, false));
        }
        return new hq2(arrayList, true);
    }

    @Override // defpackage.ma
    public void g() {
        oc1 oc1Var = oc1.c;
        oc1Var.getClass();
        oc1Var.P1().b(":call-admin-waiting-room", null);
    }

    @Override // defpackage.wp3
    public Bundle getExtras() {
        return ((ContentInfo) this.b).getExtras();
    }

    @Override // defpackage.wp3
    public int getFlags() {
        return ((ContentInfo) this.b).getFlags();
    }

    @Override // defpackage.wp3
    public ContentInfo i() {
        return (ContentInfo) this.b;
    }

    @Override // defpackage.iyc
    public void j(kyc kycVar) {
        ci6 ci6Var = (ci6) this.b;
        ci6Var.H0.j(ci6Var);
    }

    @Override // defpackage.gl8
    public void k(Object obj) {
        ((kk9) this.b).getClass();
    }

    @Override // defpackage.wp3
    public int l() {
        return ((ContentInfo) this.b).getSource();
    }

    @Override // defpackage.gl8
    public void m(Object obj) {
        ((kk9) this.b).getClass();
    }

    public List n(JSONArray jSONArray) {
        ie1 ie1VarH;
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                ie1VarH = h(ge1.a(jSONObject.getString("id")), jSONObject);
            } catch (JSONException e) {
                ((xwb) this.b).logException("ParticipantStateParser", "Can't parse one state with index=" + i + " from participantList=" + jSONArray, e);
                ie1VarH = null;
            }
            arrayList.add(ie1VarH);
        }
        return o23.T(arrayList);
    }

    @Override // defpackage.q55
    public ob9 o() {
        throw null;
    }

    @Override // defpackage.p0c
    public void o1(Object obj, k77 k77Var, Object obj2) {
        this.b = obj2;
    }

    public mv4 p() {
        return new mv4(7, hga.a((fc9) this.b));
    }

    public void s() {
        rr3 rr3Var = (rr3) this.b;
        rr3Var.viewIsAttached = true;
        rr3Var.viewWasDetached = false;
        rr3Var.attach(rr3Var.view);
    }

    public void t() {
        k77[] k77VarArr = CallBottomPanelWidget.w0;
        u01 u01VarM0 = ((CallBottomPanelWidget) this.b).m0();
        po1 po1VarR = u01VarM0.r();
        boc bocVar = po1VarR.i;
        bocVar.getClass();
        aoc aocVar = ((eoc) ((doc) bocVar).Z.getValue()).b;
        boolean zF = hhd.f(aocVar != null ? aocVar.c : null, ((oka) po1VarR.d).c().a.getId());
        aj1 aj1Var = u01VarM0.c;
        if (zF) {
            taf.o(aj1Var.Q0, hh1.C);
        } else {
            taf.o(aj1Var.Q0, ch1.C);
        }
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 11:
                return "ContentInfoCompat{" + ((ContentInfo) this.b) + "}";
            case 22:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                StringBuilder sb = new StringBuilder("NotNullProperty(");
                if (this.b != null) {
                    str = "value=" + this.b;
                } else {
                    str = "value not initialized yet";
                }
                return me4.l(sb, str, ')');
            default:
                return super.toString();
        }
    }

    @Override // defpackage.gl8
    public void u(Object obj) {
        ((kk9) this.b).getClass();
    }

    public void v(boolean z) {
        rr3 rr3Var = (rr3) this.b;
        rr3Var.viewIsAttached = false;
        rr3Var.viewWasDetached = true;
        if (rr3Var.isDetachFrozen) {
            return;
        }
        rr3Var.detach(rr3Var.view, false, z);
    }

    public void w(View view) {
        k77[] k77VarArr = CallBottomPanelWidget.w0;
        CallBottomPanelWidget callBottomPanelWidget = (CallBottomPanelWidget) this.b;
        if (!((aj1) callBottomPanelWidget.c.getValue()).u()) {
            if (callBottomPanelWidget.m0().t()) {
                callBottomPanelWidget.l0().e(callBottomPanelWidget.m0().q());
            }
        } else if (callBottomPanelWidget.m0().t()) {
            mq3 mq3VarB = pfa.a(1).d().j(view).b();
            ArrayList arrayListQ = callBottomPanelWidget.m0().q();
            ArrayList arrayList = new ArrayList(q23.H(arrayListQ, 10));
            Iterator it = arrayListQ.iterator();
            while (it.hasNext()) {
                l31 l31Var = (l31) it.next();
                arrayList.add(new pq3(l31Var.getId(), l31Var.getTitle(), Integer.valueOf(j9a.L), Integer.valueOf(l31Var.getIcon()), Integer.valueOf(j9a.G)));
            }
            nq3 nq3VarBuild = mq3VarB.e(arrayList).build();
            callBottomPanelWidget.Y = nq3VarBuild;
            nq3VarBuild.q(callBottomPanelWidget);
        }
    }

    @Override // defpackage.dj7
    public void x(gj7 gj7Var, long j, long j2, boolean z) {
        ((uy3) this.b).w((nja) gj7Var, j, j2);
    }

    public void y(ImageCaptureException imageCaptureException) {
        udd.q(lv1.class.getName(), "capture image with error");
        ju1 ju1Var = ((CameraxCameraApiView) this.b).w0;
        if (ju1Var != null) {
            ((gvf) ju1Var).i(new CameraExceptionImpl(imageCaptureException));
        }
    }

    public void z() {
        ci6 ci6Var = (ci6) this.b;
        int i = ci6Var.I0 - 1;
        ci6Var.I0 = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (pj6 pj6Var : ci6Var.K0) {
            pj6Var.d();
            i2 += pj6Var.X0.a;
        }
        uoe[] uoeVarArr = new uoe[i2];
        int i3 = 0;
        for (pj6 pj6Var2 : ci6Var.K0) {
            pj6Var2.d();
            int i4 = pj6Var2.X0.a;
            int i5 = 0;
            while (i5 < i4) {
                pj6Var2.d();
                uoeVarArr[i3] = pj6Var2.X0.a(i5);
                i5++;
                i3++;
            }
        }
        ci6Var.J0 = new woe(uoeVarArr);
        ci6Var.H0.c(ci6Var);
    }

    public /* synthetic */ lv1(int i, boolean z) {
        this.a = i;
    }

    public lv1(Context context) {
        this.a = 16;
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        oneMeDraweeView.setId(gaa.a);
        oneMeDraweeView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        y66 y66Var = (y66) oneMeDraweeView.getHierarchy();
        int i = faa.a;
        jlc jlcVar = jlc.h;
        y66Var.i(y66Var.b.getDrawable(i), 1);
        glc glcVarF = y66Var.f(1);
        if (!at7.o(glcVarF.X, jlcVar)) {
            glcVarF.X = jlcVar;
            glcVarF.Y = null;
            glcVarF.p();
            glcVarF.invalidateSelf();
        }
        this.b = oneMeDraweeView;
    }

    public lv1(zl3 zl3Var) {
        this.a = 10;
        this.b = new nfc(10, zl3Var);
    }

    public lv1(int i) {
        this.a = i;
        switch (i) {
            case LangUtils.HASH_SEED /* 17 */:
                this.b = new q16(5, 1, (byte) 0);
                break;
            case 28:
                this.b = new LruCache(10);
                break;
            default:
                this.b = fc9.c();
                break;
        }
    }

    public lv1(Object obj) {
        this.a = 19;
        this.b = (InputContentInfo) obj;
    }

    public lv1(ContentInfo contentInfo) {
        this.a = 11;
        contentInfo.getClass();
        this.b = p20.m(contentInfo);
    }
}

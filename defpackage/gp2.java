package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class gp2 extends taf {
    public static final /* synthetic */ k77[] M0 = {new hc9(gp2.class, "createChannelJob", "getCreateChannelJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, gp2.class, "updateChannelJob", "getUpdateChannelJob()Lkotlinx/coroutines/Job;")};
    public final t97 A0;
    public final t97 B0;
    public final grd C0;
    public final t0c D0;
    public final l05 E0;
    public final l05 F0;
    public final AtomicLong G0;
    public final e3 H0;
    public final e3 I0;
    public volatile String J0;
    public String K0;
    public String L0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final long[] b;
    public final kpd c;
    public final xzc o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public gp2(long[] jArr, kpd kpdVar) {
        ipd ipdVar = ipd.a;
        xzc xzcVarB = ipdVar.b();
        r7e r7eVarD = ipdVar.getAccessor().d(pk.class);
        r7e r7eVarD2 = ipdVar.getAccessor().d(pae.class);
        r7e r7eVarD3 = ipdVar.getAccessor().d(qna.class);
        r7e r7eVarD4 = ipdVar.getAccessor().d(mg5.class);
        r7e r7eVarD5 = ipdVar.getAccessor().d(t52.class);
        r7e r7eVarF = ipdVar.getAccessor().f();
        r7e r7eVarD6 = ipdVar.getAccessor().d(tt0.class);
        r7e r7eVarD7 = ipdVar.getAccessor().d(hba.class);
        r7e r7eVarD8 = ipdVar.getAccessor().d(Context.class);
        r7e r7eVarD9 = ipdVar.getAccessor().d(yv3.class);
        r7e r7eVarD10 = ipdVar.getAccessor().d(jb5.class);
        this.b = jArr;
        this.c = kpdVar;
        this.o = xzcVarB;
        this.X = r7eVarD;
        this.Y = r7eVarD3;
        this.Z = r7eVarD2;
        this.w0 = r7eVarD4;
        this.x0 = r7eVarD5;
        this.y0 = r7eVarF;
        this.z0 = r7eVarD6;
        this.A0 = r7eVarD7;
        this.B0 = r7eVarD8;
        grd grdVarA = hrd.a(new zo2(null, null, null));
        this.C0 = grdVarA;
        this.D0 = new t0c(grdVarA);
        this.E0 = new l05(0);
        this.F0 = new l05(0);
        this.G0 = new AtomicLong();
        this.H0 = hwf.t();
        this.I0 = hwf.t();
        this.K0 = "";
        this.L0 = "";
        if (kpdVar == kpd.o) {
            ez3.N(new ck5(new s0c(((yv3) r7eVarD9.getValue()).a), new bp2(this, r7eVarD2, r7eVarD10, null), 5), this.a);
        }
    }

    public static final void q(gp2 gp2Var, long j) {
        String strY;
        grd grdVar = gp2Var.C0;
        String str = ((zo2) grdVar.getValue()).a;
        String str2 = ((zo2) grdVar.getValue()).b;
        if (str2 == null || (strY = at7.y(str2)) == null) {
            strY = null;
        }
        if (str == null) {
            return;
        }
        if (strY != null) {
            t52 t52Var = (t52) gp2Var.x0.getValue();
            t52Var.getClass();
            udd.q("t52", "changeChatIcon, chatId = " + j + ", path = " + strY);
            t52Var.c(j, z52.b);
            t52Var.h(j, false, new q52(strY, 0));
            t52Var.m.c(new mw2(Collections.singletonList(Long.valueOf(j)), false));
        }
        RectF rectF = ((zo2) grdVar.getValue()).c;
        pk pkVar = (pk) gp2Var.X.getValue();
        d10 d10VarG = xs7.g(rectF);
        gy9 gy9Var = (gy9) pkVar;
        if (gy9Var.o(j)) {
            ((luf) gy9Var.e.getValue()).b(new f02(((j2b) gy9Var.z()).a.n(), str, j, d10VarG));
        }
    }

    public final void r(String str, RectF rectF, Rect rect) {
        Object kccVar;
        try {
            kccVar = xs7.i(str, rect, ipd.a.b());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (mcc.a(kccVar) != null) {
            udd.q(gp2.class.getName(), "local crop failed. Crop will be applied after update from server");
        }
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        this.C0.m(null, new zo2(str, (String) kccVar, rectF));
    }

    public final void s() {
        Object kccVar;
        if (!((qna) this.Y.getValue()).b(qna.l)) {
            taf.o(this.E0, po2.b);
            return;
        }
        try {
            this.J0 = String.valueOf(System.currentTimeMillis());
            Uri uriFromFile = Uri.fromFile(((mg5) this.w0.getValue()).q(this.J0));
            String string = uriFromFile.toString();
            int i = js.d;
            if (!string.startsWith("content://")) {
                uriFromFile = ((mg5) this.w0.getValue()).f((Context) this.B0.getValue(), gt0.N(uriFromFile));
            }
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", uriFromFile);
            intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
            kccVar = intent;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            t();
            udd.s(gp2.class.getName(), "capturePhoto: failed to capture photo", thA);
        }
        if (!(kccVar instanceof kcc)) {
            taf.o(this.E0, new oo2((Intent) kccVar));
        }
    }

    public final void t() {
        this.J0 = null;
        hba hbaVar = (hba) this.A0.getValue();
        hbaVar.h(new hge(cic.s));
        hbaVar.f(new vba(phc.J));
        hbaVar.j();
    }

    public final void u() {
        this.J0 = null;
        hba hbaVar = (hba) this.A0.getValue();
        hbaVar.h(new hge(cic.u));
        hbaVar.f(new vba(phc.J));
        hbaVar.j();
    }
}

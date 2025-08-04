package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Handler;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import javax.inject.Provider;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.photo.PhotoViewerWidget;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public class lhd implements gm8, ta9, dd1, gl1, of3, hw7, vc9, i8, i36, rpa, hib {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ lhd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static chd o(lhd lhdVar, Context context, int i) {
        lhdVar.getClass();
        int i2 = gaa.j;
        htd htdVar = (htd) lhdVar.b;
        return i == i2 ? new hr7(context, htdVar, 81, 2) : i == gaa.i ? new hr7(context, htdVar, 81, 0) : new hr7(context, htdVar, 81, 1);
    }

    public void A(raf rafVar) {
        k77[] k77VarArr = CallTopPanelWidget.o;
        taf.o(((CallTopPanelWidget) this.b).m0().b.Q0, new dh1(rafVar));
    }

    public void B() {
        View viewFindViewById;
        View view = (View) this.b;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new mg(viewFindViewById, 6));
    }

    @Override // defpackage.pm1
    public void G(le1 le1Var) {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = ((pg1) q51Var).a;
        if (callScreen.z0().q(callScreen.u0().g)) {
            CallScreen.o0(callScreen);
        }
    }

    @Override // defpackage.ta9
    public void H() {
    }

    @Override // defpackage.ta9
    public void I() {
        ((k40) this.b).h();
    }

    @Override // defpackage.ta9
    public void K() {
        k40 k40Var = (k40) this.b;
        Long l = (Long) k40Var.Z;
        va9 va9Var = (va9) k40Var.c;
        long jL = ((nb9) va9Var).l();
        if (l != null && l.longValue() == jL) {
            return;
        }
        if (((Long) k40Var.Z) == null) {
            k40Var.Z = Long.valueOf(((nb9) va9Var).l());
        }
        if (k40Var.b) {
            return;
        }
        ((hcd) k40Var.o).g(new i40(new hge(b8a.a)));
        k40Var.h();
    }

    @Override // defpackage.ta9
    public void N() {
        k40 k40Var = (k40) this.b;
        k40Var.h();
        ((hcd) k40Var.o).g(h40.a);
    }

    @Override // defpackage.pm1
    public void P() {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        ((pg1) q51Var).a.z0().Z.c();
    }

    @Override // defpackage.pm1
    public void S(le1 le1Var) {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        ((pg1) q51Var).a.z0().v(le1Var);
    }

    @Override // defpackage.i36, defpackage.zhd
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 8:
                Throwable th = (Throwable) obj;
                wy1 wy1Var = (wy1) this.b;
                udd.s(wy1Var.Z, "onUploadFailed: failed", th);
                jee jeeVarS = wy1Var.s();
                long j = wy1Var.b;
                jeeVarS.d(j);
                wy1Var.z();
                wy1Var.y();
                wy1Var.t().c(new jh0(j, th instanceof TamErrorException ? ((TamErrorException) th).a : new uae("internal-error", th.toString(), null)));
                break;
            default:
                p14 p14Var = (p14) this.b;
                p14Var.getClass();
                p14Var.b.run();
                break;
        }
    }

    @Override // defpackage.vc9
    public ws6 b(int i) {
        return ((le4) this.b).b(i);
    }

    @Override // defpackage.dd1, defpackage.qj1
    public void c() {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = ((pg1) q51Var).a;
        callScreen.t0().d(3, 2);
        String str = oyb.g;
        oyb.R(callScreen.getContext(), at7.W(callScreen.z0().s().k));
    }

    @Override // defpackage.dd1, defpackage.qj1
    public void d() {
        q51 q51Var;
        int i = 3;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = ((pg1) q51Var).a;
        callScreen.t0().d(1, 2);
        hhd.q(callScreen.getContext(), at7.W(callScreen.z0().s().k));
        if (hhd.y()) {
            String string = callScreen.getContext().getString(ftb.call_link_share_dialog_share_link_copy);
            hba hbaVar = new hba(callScreen);
            hbaVar.i(string);
            hbaVar.d(new bm1(i, null));
            int i2 = 0;
            hbaVar.c(new pba(i2, i2, i));
            hbaVar.j();
        }
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        ((pp6) this.b).close();
    }

    @Override // defpackage.gm8
    public void f(pl8 pl8Var, boolean z) {
        if (pl8Var instanceof w0e) {
            ((w0e) pl8Var).O0.k().c(false);
        }
        gm8 gm8Var = ((i7) this.b).X;
        if (gm8Var != null) {
            gm8Var.f(pl8Var, z);
        }
    }

    @Override // defpackage.rpa
    public void g() {
        k77[] k77VarArr = PhotoViewerWidget.X;
        PhotoViewerWidget photoViewerWidget = (PhotoViewerWidget) this.b;
        photoViewerWidget.o0().B(photoViewerWidget.m0(), photoViewerWidget.l0());
    }

    @Override // javax.inject.Provider
    public Object get() {
        return ((Provider) this.b).get();
    }

    @Override // defpackage.dd1, defpackage.qj1
    public void h() {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        ((pg1) q51Var).a.z0().r();
    }

    @Override // defpackage.rpa
    public void i() {
        Object targetController = ((PhotoViewerWidget) this.b).getTargetController();
        tpa tpaVar = targetController instanceof tpa ? (tpa) targetController : null;
        if (tpaVar != null) {
            ((ChatMediaViewerScreen) tpaVar).E0(false);
        }
    }

    @Override // defpackage.dd1, defpackage.i91
    public void j() {
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || ((r51) ((wwc) v51Var).b).S0 == null) {
            return;
        }
        oc1.c.getClass();
    }

    @Override // defpackage.vc9
    public yc9 k(String str) {
        return new mod(13, ((le4) this.b).k(str));
    }

    @Override // defpackage.dd1, defpackage.qj1
    public void l() {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = ((pg1) q51Var).a;
        callScreen.t0().d(2, 2);
        aj1 aj1VarZ0 = callScreen.z0();
        aj1VarZ0.getClass();
        taf.o(aj1VarZ0.Q0, new qh1(at7.W(aj1VarZ0.s().k)));
    }

    public ay3 m() {
        Context context = (Context) this.b;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        ay3 ay3Var = new ay3();
        ay3Var.a = oj4.a(urd.b);
        ea6 ea6Var = new ea6(17, context);
        ay3Var.b = ea6Var;
        ay3Var.c = oj4.a(new afc(ea6Var, new w4g(ea6Var)));
        ea6 ea6Var2 = ay3Var.b;
        ay3Var.o = new jj7(ea6Var2);
        Provider providerA = oj4.a(new x3a(12, ea6Var2));
        ay3Var.X = providerA;
        Provider providerA2 = oj4.a(new ez2(ay3Var.o, providerA));
        ay3Var.Y = providerA2;
        gvf gvfVar = new gvf(24);
        ea6 ea6Var3 = ay3Var.b;
        ns7 ns7Var = n06.d;
        j8e j8eVar = new j8e();
        j8eVar.a = ea6Var3;
        j8eVar.b = providerA2;
        j8eVar.c = gvfVar;
        j8eVar.o = ns7Var;
        Provider provider = ay3Var.a;
        Provider provider2 = ay3Var.c;
        ja4 ja4Var = new ja4(provider, provider2, j8eVar, providerA2, providerA2);
        gf6 gf6Var = a06.g;
        ns7 ns7Var2 = n06.d;
        km4 km4Var = new km4();
        km4Var.b = ea6Var3;
        km4Var.c = provider2;
        km4Var.a = providerA2;
        km4Var.o = j8eVar;
        km4Var.X = provider;
        km4Var.Y = providerA2;
        km4Var.Z = gf6Var;
        km4Var.w0 = ns7Var2;
        km4Var.x0 = providerA2;
        nxc nxcVar = new nxc();
        nxcVar.a = provider;
        nxcVar.b = providerA2;
        nxcVar.c = j8eVar;
        nxcVar.o = providerA2;
        ay3Var.Z = oj4.a(new ja4(ja4Var, km4Var, nxcVar));
        return ay3Var;
    }

    @Override // defpackage.ta9
    public void n() {
        ((k40) this.b).h();
    }

    @Override // defpackage.rpa
    public void p() {
        k77[] k77VarArr = PhotoViewerWidget.X;
        PhotoViewerWidget photoViewerWidget = (PhotoViewerWidget) this.b;
        photoViewerWidget.o0().z(photoViewerWidget.m0(), photoViewerWidget.l0());
    }

    @Override // defpackage.ta9
    public void q() {
    }

    public void r(oq6 oq6Var, long j) {
        Bitmap underlyingBitmap;
        CloseableStaticBitmap closeableStaticBitmap = oq6Var instanceof CloseableStaticBitmap ? (CloseableStaticBitmap) oq6Var : null;
        if (closeableStaticBitmap == null || (underlyingBitmap = closeableStaticBitmap.getUnderlyingBitmap()) == null) {
            return;
        }
        ((zd) ((knc) this.b)).c(new kn0(underlyingBitmap, 0), j + ".jpg");
    }

    public Pattern s(String str) {
        Object obj;
        og0 og0Var = (og0) this.b;
        synchronized (og0Var) {
            obj = ((q7c) og0Var.c).get(str);
        }
        Pattern patternCompile = (Pattern) obj;
        if (patternCompile == null) {
            patternCompile = Pattern.compile(str);
            og0 og0Var2 = (og0) this.b;
            synchronized (og0Var2) {
                ((q7c) og0Var2.c).put(str, patternCompile);
            }
        }
        return patternCompile;
    }

    public void t() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void u(Exception exc) {
        ez3.B("Audio sink error", exc);
        qe4 qe4Var = ((m28) this.b).V1;
        Handler handler = (Handler) qe4Var.b;
        if (handler != null) {
            handler.post(new v50(qe4Var, exc, 1));
        }
    }

    @Override // defpackage.pm1
    public void v(le1 le1Var, Point point) {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        ((pg1) q51Var).a.z0().x(le1Var, point);
    }

    @Override // defpackage.i8
    public void w(Object obj) {
        h8 h8Var = (h8) obj;
        c cVar = (c) this.b;
        qx5 qx5Var = (qx5) cVar.F.pollLast();
        if (qx5Var == null) {
            return;
        }
        a aVarC = cVar.c.c(qx5Var.a);
        if (aVarC == null) {
            return;
        }
        aVarC.t0(qx5Var.b, h8Var.a, h8Var.b);
    }

    @Override // defpackage.gm8
    public boolean x(pl8 pl8Var) {
        i7 i7Var = (i7) this.b;
        if (pl8Var == i7Var.c) {
            return false;
        }
        ((w0e) pl8Var).P0.getClass();
        i7Var.getClass();
        gm8 gm8Var = i7Var.X;
        if (gm8Var != null) {
            return gm8Var.x(pl8Var);
        }
        return false;
    }

    @Override // defpackage.pm1
    public void y(le1 le1Var) {
        q51 q51Var;
        v51 v51Var = ((w51) this.b).N0;
        if (v51Var == null || (q51Var = ((r51) ((wwc) v51Var).b).S0) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        yl1 yl1Var = ((pg1) q51Var).a.z0().Z;
        yl1Var.getClass();
        if (le1Var.equals(le1.c)) {
            return;
        }
        po1 po1Var = yl1Var.b;
        if (((zw3) po1Var.b().getValue()).h) {
            po1Var.h(le1Var, false);
        }
    }

    @Override // defpackage.ta9
    public void z() {
        ((k40) this.b).h();
    }

    public lhd(un6 un6Var) {
        this.a = 4;
        a24.o(un6Var);
        this.b = un6Var;
    }

    public lhd(int i, byte b) {
        this.a = i;
        switch (i) {
            case 13:
                this.b = new le4(4);
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                this.b = (ExtraSupportedSurfaceCombinationsQuirk) zf4.a.j(ExtraSupportedSurfaceCombinationsQuirk.class);
                break;
            case 19:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
        }
    }

    public lhd(int i) {
        this.a = 25;
        og0 og0Var = new og0((char) 0, 16);
        og0Var.b = i;
        og0Var.c = new q7c(og0Var, ((i * 4) / 3) + 1);
        this.b = og0Var;
    }

    public lhd(xe6 xe6Var) {
        this.a = 18;
        this.b = (IncorrectJpegMetadataQuirk) xe6Var.j(IncorrectJpegMetadataQuirk.class);
    }
}

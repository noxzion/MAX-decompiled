package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.c;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.LinkedHashMap;
import java.util.Map;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.messages.location.TamSupportMapFragment;

/* loaded from: classes2.dex */
public final class af9 extends v2 implements gne, xhe, ge9 {
    public final g2b A0;
    public final qmc B0;
    public final rf4 C0;
    public final boolean D0;
    public final ezd E0;
    public TamSupportMapFragment F0;
    public AppCompatImageView G0;
    public Group H0;
    public OneMeButton I0;
    public OneMeButton J0;
    public n97 K0;
    public gd9 L0;
    public ViewStub M0;
    public ef9 N0;
    public nt7 O0;
    public kt7 P0;
    public zg4 Q0;
    public ValueAnimator R0;
    public hm7 S0;
    public final w6a X;
    public final di3 Y;
    public final st7 Z;
    public final n83 o;
    public final bd w0;
    public final c x0;
    public final long y0;
    public final tg z0;

    public af9(Context context, ViewGroup viewGroup, w6a w6aVar, di3 di3Var, st7 st7Var, bd bdVar, c cVar, long j, tg tgVar, j2b j2bVar, qmc qmcVar, rf4 rf4Var, boolean z, ezd ezdVar) {
        super(context);
        this.o = new n83();
        this.X = w6aVar;
        this.Y = di3Var;
        this.Z = st7Var;
        this.w0 = bdVar;
        this.x0 = cVar;
        this.y0 = j;
        this.z0 = tgVar;
        this.A0 = j2bVar;
        this.B0 = qmcVar;
        this.C0 = rf4Var;
        this.D0 = z;
        this.E0 = ezdVar;
        m(viewGroup, zrb.frg_location_map);
    }

    public final void A(final long j, final boolean z) {
        mv9 mv9Var;
        final nt7 nt7Var = this.O0;
        if (nt7Var == null) {
            return;
        }
        final long j2 = nt7Var.q;
        nt7Var.q = j;
        tic.b(nt7Var.r);
        st7 st7Var = nt7Var.e;
        Context context = (Context) this.b;
        synchronized (st7Var) {
            mv9Var = new mv9(1, new e44(st7Var, 20, context));
        }
        yhd yhdVarI = mv9Var.m(nt7Var.f).i(de.a());
        pn1 pn1Var = new pn1(new of3() { // from class: rh0
            @Override // defpackage.of3
            public final void accept(Object obj) {
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = nt7Var.b;
                sh0 sh0Var = (sh0) linkedHashMap.get(Long.valueOf(j2));
                boolean z2 = z;
                if (sh0Var != null) {
                    c9 c9Var = sh0Var.a;
                    if (z2) {
                        c9Var.w((om0) map.get(rt7.a));
                    } else {
                        c9Var.w((om0) map.get(rt7.c));
                    }
                    c9Var.y();
                }
                sh0 sh0Var2 = (sh0) linkedHashMap.get(Long.valueOf(j));
                if (sh0Var2 != null) {
                    c9 c9Var2 = sh0Var2.a;
                    if (z2) {
                        c9Var2.w((om0) map.get(rt7.b));
                    } else {
                        c9Var2.w((om0) map.get(rt7.o));
                    }
                    c9Var2.y();
                }
            }
        }, 2, new pv0(26));
        yhdVarI.k(pn1Var);
        nt7Var.r = pn1Var;
    }

    public final void B(double d, double d2, boolean z) {
        if (this.O0 == null) {
            return;
        }
        if (z) {
            double[] dArrD = D();
            if (this.H0.getVisibility() == 0 && Math.abs(dArrD[0] - d) <= 0.001d && Math.abs(dArrD[1] - d2) <= 0.001d) {
                F();
            }
        }
        nt7 nt7Var = this.O0;
        nt7Var.g.getClass();
        LatLng latLng = new LatLng(d, d2);
        try {
            m1g m1gVar = mt0.i;
            a24.p(m1gVar, "CameraUpdateFactory is not initialized");
            Parcel parcelG0 = m1gVar.G0();
            u1g.b(parcelG0, latLng);
            Parcel parcelR = m1gVar.R(parcelG0, 8);
            un6 un6VarK0 = ks9.K0(parcelR.readStrongBinder());
            parcelR.recycle();
            nt7Var.e(new gvf(6, new mod(un6VarK0)), true);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(java.util.List r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af9.C(java.util.List, boolean):void");
    }

    public final double[] D() {
        nt7 nt7Var = this.O0;
        if (nt7Var == null) {
            return new double[]{1.401298464324817E-45d, 1.401298464324817E-45d};
        }
        LatLng latLng = ((CameraPosition) nt7Var.d.B().b).a;
        return new double[]{latLng.a, latLng.b};
    }

    public final kt7 E() {
        boolean z;
        boolean z2;
        nt7 nt7Var = this.O0;
        if (nt7Var == null) {
            return null;
        }
        mod modVar = nt7Var.d;
        CameraPosition cameraPosition = (CameraPosition) modVar.B().b;
        LatLng latLng = cameraPosition.a;
        double d = latLng.a;
        qe4 qe4Var = (qe4) modVar.b;
        vle vleVar = qe4Var.z() != null ? new vle(qe4Var.z()) : null;
        boolean z3 = true;
        if (vleVar != null) {
            ple pleVar = (ple) vleVar.a;
            pleVar.getClass();
            g2g g2gVar = (g2g) pleVar.a;
            try {
                Parcel parcelR = g2gVar.R(g2gVar.G0(), 9);
                int i = u1g.a;
                z2 = parcelR.readInt() != 0;
                parcelR.recycle();
                try {
                    Parcel parcelR2 = g2gVar.R(g2gVar.G0(), 13);
                    z = parcelR2.readInt() != 0;
                    parcelR2.recycle();
                } catch (RemoteException e) {
                    throw new RuntimeRemoteException(e);
                }
            } catch (RemoteException e2) {
                throw new RuntimeRemoteException(e2);
            }
        } else {
            z = false;
            z2 = false;
        }
        kt7 kt7Var = new kt7();
        kt7Var.a = d;
        kt7Var.b = latLng.b;
        kt7Var.c = z2;
        kt7Var.d = z;
        qe4Var.getClass();
        try {
            x3g x3gVar = (x3g) qe4Var.b;
            Parcel parcelR3 = x3gVar.R(x3gVar.G0(), 21);
            int i2 = u1g.a;
            if (parcelR3.readInt() == 0) {
                z3 = false;
            }
            parcelR3.recycle();
            kt7Var.e = z3;
            kt7Var.f = modVar.C();
            kt7Var.g = cameraPosition.b;
            kt7Var.h = cameraPosition.c;
            kt7Var.i = cameraPosition.o;
            return new kt7(kt7Var);
        } catch (RemoteException e3) {
            throw new RuntimeRemoteException(e3);
        }
    }

    public final void F() {
        int i = 2;
        ValueAnimator valueAnimator = this.R0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -this.Q0.n);
        this.R0 = valueAnimatorOfFloat;
        tg tgVar = this.z0;
        valueAnimatorOfFloat.setInterpolator(tgVar.a.p());
        this.R0.setDuration(tgVar.a.b());
        this.R0.setRepeatMode(2);
        this.R0.setRepeatCount(1);
        this.R0.addUpdateListener(new c00(i, this));
        this.R0.start();
    }

    @Override // defpackage.xhe
    public final void c() {
        View view = (View) this.c;
        if (view == null) {
            return;
        }
        ((View) this.c).setBackgroundColor(km4.y0.r(view).b().f);
        this.G0.setImageTintList(ColorStateList.valueOf(-16745729));
    }

    @Override // defpackage.v2
    public final void n() {
        ViewGroup viewGroup = (ViewGroup) ((View) this.c);
        View neaVar = new nea(viewGroup.getContext(), 4);
        neaVar.setId(yqb.frg_location_map__toolbar);
        neaVar.setLayoutParams(new re3(-1, -2));
        re3 re3Var = (re3) neaVar.getLayoutParams();
        re3Var.i = 0;
        re3Var.t = 0;
        re3Var.v = 0;
        neaVar.setLayoutParams(re3Var);
        viewGroup.addView(neaVar);
        ((View) this.c).getContext();
        this.Q0 = zg4.b();
        nea neaVar2 = (nea) ((View) this.c).findViewById(yqb.frg_location_map__toolbar);
        neaVar2.setTitle(cic.R2);
        neaVar2.setForm(fea.a);
        neaVar2.setLeftActions(new wda(new l(12, this)));
        this.F0 = (TamSupportMapFragment) this.x0.D(yqb.frg_location_map__map);
        this.G0 = (AppCompatImageView) ((View) this.c).findViewById(yqb.frg_location_map__marker_head);
        this.H0 = (Group) ((View) this.c).findViewById(yqb.frg_location_map__marker_group);
        OneMeButton oneMeButton = (OneMeButton) ((View) this.c).findViewById(yqb.frg_location_map__current_location_fab);
        this.I0 = oneMeButton;
        v0a v0aVar = v0a.c;
        oneMeButton.setSize(v0aVar);
        OneMeButton oneMeButton2 = this.I0;
        u0a u0aVar = u0a.a;
        oneMeButton2.setMode(u0aVar);
        OneMeButton oneMeButton3 = this.I0;
        s0a s0aVar = s0a.a;
        oneMeButton3.setAppearance(s0aVar);
        this.I0.d(Integer.valueOf(phc.q0), true);
        OneMeButton oneMeButton4 = (OneMeButton) ((View) this.c).findViewById(yqb.frg_location_map__layer_fab);
        this.J0 = oneMeButton4;
        oneMeButton4.setSize(v0aVar);
        this.J0.setMode(u0aVar);
        this.J0.setAppearance(s0aVar);
        this.J0.d(Integer.valueOf(zhc.F), true);
        final int i = 0;
        s16 s16Var = new s16(this) { // from class: ci0
            public final /* synthetic */ af9 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        af9 af9Var = this.b;
                        af9Var.w0.f("LOCATION_MAP_TYPE_NORMAL");
                        af9Var.o(new ai0(10));
                        break;
                    case 1:
                        af9 af9Var2 = this.b;
                        af9Var2.w0.f("LOCATION_MAP_TYPE_SATELLITE");
                        af9Var2.o(new ai0(9));
                        break;
                    default:
                        af9 af9Var3 = this.b;
                        af9Var3.w0.f("LOCATION_MAP_TYPE_HYBRID");
                        af9Var3.o(new ai0(1));
                        break;
                }
                return jue.a;
            }
        };
        final int i2 = 1;
        s16 s16Var2 = new s16(this) { // from class: ci0
            public final /* synthetic */ af9 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        af9 af9Var = this.b;
                        af9Var.w0.f("LOCATION_MAP_TYPE_NORMAL");
                        af9Var.o(new ai0(10));
                        break;
                    case 1:
                        af9 af9Var2 = this.b;
                        af9Var2.w0.f("LOCATION_MAP_TYPE_SATELLITE");
                        af9Var2.o(new ai0(9));
                        break;
                    default:
                        af9 af9Var3 = this.b;
                        af9Var3.w0.f("LOCATION_MAP_TYPE_HYBRID");
                        af9Var3.o(new ai0(1));
                        break;
                }
                return jue.a;
            }
        };
        final int i3 = 2;
        s16 s16Var3 = new s16(this) { // from class: ci0
            public final /* synthetic */ af9 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        af9 af9Var = this.b;
                        af9Var.w0.f("LOCATION_MAP_TYPE_NORMAL");
                        af9Var.o(new ai0(10));
                        break;
                    case 1:
                        af9 af9Var2 = this.b;
                        af9Var2.w0.f("LOCATION_MAP_TYPE_SATELLITE");
                        af9Var2.o(new ai0(9));
                        break;
                    default:
                        af9 af9Var3 = this.b;
                        af9Var3.w0.f("LOCATION_MAP_TYPE_HYBRID");
                        af9Var3.o(new ai0(1));
                        break;
                }
                return jue.a;
            }
        };
        int iX = a24.X(240 * dh4.c().getDisplayMetrics().density);
        Context context = (Context) this.b;
        n97 n97Var = new n97(context, iX);
        n97Var.d = false;
        Integer num = null;
        int i4 = 14;
        n97Var.a.a(p23.B(new oq3(new hge(cic.u0), num, s16Var, i4), new oq3(new hge(cic.v0), num, s16Var2, i4), new oq3(new hge(cic.t0), num, s16Var3, i4)), new bk(7, n97Var));
        this.K0 = n97Var;
        this.L0 = new gd9(new le9((Context) this.b, this.X, this.Y, this.A0, this.C0, (ViewStub) ((View) this.c).findViewById(yqb.frg_location_map__contact_location)), new yu7(this.y0, 0), this);
        this.M0 = (ViewStub) ((View) this.c).findViewById(yqb.frg_location_map__send_location);
        this.N0 = new ef9(context, this.D0);
        this.F0.r1.setListener(this);
        final int i5 = 0;
        at7.i(this.J0, new j6(this) { // from class: di0
            public final /* synthetic */ af9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i5) {
                    case 0:
                        af9 af9Var = this.b;
                        af9Var.K0.showAsDropDown(af9Var.J0, 0, zg4.a(12.0f), 8388693);
                        break;
                    default:
                        this.b.o(new ai0(3));
                        break;
                }
            }
        });
        final int i6 = 1;
        at7.i(this.I0, new j6(this) { // from class: di0
            public final /* synthetic */ af9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i6) {
                    case 0:
                        af9 af9Var = this.b;
                        af9Var.K0.showAsDropDown(af9Var.J0, 0, zg4.a(12.0f), 8388693);
                        break;
                    default:
                        this.b.o(new ai0(3));
                        break;
                }
            }
        });
        this.E0.getClass();
    }
}

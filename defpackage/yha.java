package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.fragment.app.a;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class yha implements bia {
    public Object X;
    public Object Y;
    public Object Z;
    public Object a;
    public Object b;
    public Object c;
    public final Object o;
    public Object w0;

    public yha(iw0 iw0Var, av3 av3Var) {
        this.a = iw0Var;
        this.b = av3Var;
        this.c = new ft4(iw0Var.c, iw0Var.d, 1.0d);
        this.o = new ft4(iw0Var.f, iw0Var.g, 0.0d);
        this.X = new ft4(iw0Var.k, 0.0d, 2);
        this.Y = new ft4(iw0Var.j, 0.0d, 2);
        this.Z = new ft4(iw0Var.w, iw0Var.x, 4);
        this.w0 = new ft4(iw0Var.y, iw0Var.z, 4);
    }

    @Override // defpackage.bia
    public double a(double d, double d2, double d3, boolean z) {
        double dPow;
        ft4 ft4Var = (ft4) this.o;
        ft4Var.a(d);
        ft4 ft4Var2 = (ft4) this.w0;
        u16 u16Var = (u16) this.b;
        ft4 ft4Var3 = (ft4) this.X;
        ft4 ft4Var4 = (ft4) this.Y;
        ft4 ft4Var5 = (ft4) this.Z;
        if (z) {
            ft4Var5.a(d3);
            u16Var.invoke("EMAs: rtt=" + ft4Var.d + " bitrateE=" + ft4Var5.d + " bitrateR=" + ft4Var2.d);
        } else {
            ft4Var4.a(d2);
            ft4Var3.a(d2);
            u16Var.invoke("EMAs: rtt=" + ft4Var.d + " lossFast=" + ft4Var4.d + " lossSlow=" + ft4Var3.d);
        }
        double d4 = ft4Var.d;
        iw0 iw0Var = (iw0) this.a;
        double d5 = iw0Var.n;
        double dPow2 = 0.0d;
        double d6 = 1.0d;
        if (d5 <= 0.0d || d4 <= d5) {
            int iW = a24.W((d4 - iw0Var.e) / iw0Var.h);
            if (iW < 0) {
                iW = 0;
            }
            dPow = Math.pow(1.0d - iw0Var.i, iW);
        } else {
            dPow = 0.0d;
        }
        if (!z) {
            double d7 = ft4Var3.d;
            double d8 = ft4Var4.d;
            double d9 = iw0Var.o;
            if (d9 <= 0.0d || d8 <= d9) {
                double d10 = iw0Var.p;
                if (d10 <= 0.0d || d7 <= d10) {
                    if (iw0Var.q) {
                        dPow2 = Math.pow(1.0d - iw0Var.t, a24.W((d7 - iw0Var.r) / iw0Var.s) >= 0 ? r9 : 0);
                    } else if (d8 > 0.0d) {
                        d6 = (1.0d - (d8 * iw0Var.l)) - (d7 * iw0Var.m);
                    }
                }
            }
            return dPow * dPow2;
        }
        if (iw0Var.u) {
            double d11 = ft4Var2.d;
            double d12 = ft4Var5.d;
            if (!Double.isInfinite(d11) && !Double.isNaN(d11) && !Double.isInfinite(d12) && !Double.isNaN(d12)) {
                double dMin = 1.0d - ((1.0d - (Math.min(d12, d11) / Math.max(d12, d11))) * iw0Var.v);
                if (dMin <= 1.0d) {
                    d6 = dMin;
                }
            }
        }
        dPow2 = d6;
        return dPow * dPow2;
    }

    @Override // defpackage.bia
    public void b(double d) {
        ((ft4) this.w0).a(d);
    }

    public void c(int i) {
        while (!((LinkedList) this.c).isEmpty() && ((h0g) ((LinkedList) this.c).getLast()).a() >= i) {
            ((LinkedList) this.c).removeLast();
        }
    }

    public void d(Bundle bundle, h0g h0gVar) {
        if (((v2b) this.a) != null) {
            h0gVar.b();
            return;
        }
        if (((LinkedList) this.c) == null) {
            this.c = new LinkedList();
        }
        ((LinkedList) this.c).add(h0gVar);
        if (bundle != null) {
            Bundle bundle2 = (Bundle) this.b;
            if (bundle2 == null) {
                this.b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        this.Y = (fzd) this.o;
        e();
    }

    public void e() {
        Activity activity = (Activity) this.Z;
        if (activity == null || ((fzd) this.Y) == null || ((v2b) this.a) != null) {
            return;
        }
        try {
            int i = iu7.p;
            synchronized (iu7.class) {
                iu7.D(activity);
            }
            s4g s4gVarJ0 = pfa.H((Activity) this.Z).J0(new ks9((Activity) this.Z));
            if (s4gVarJ0 == null) {
                return;
            }
            ((fzd) this.Y).b(new v2b((a) this.X, s4gVarJ0));
            ArrayList arrayList = (ArrayList) this.w0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((v2b) this.a).k((x3e) it.next());
            }
            arrayList.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }

    @Override // defpackage.bia
    public void reset() {
        ft4 ft4Var = (ft4) this.c;
        ft4Var.d = ft4Var.c;
        ft4 ft4Var2 = (ft4) this.o;
        ft4Var2.d = ft4Var2.c;
        ft4 ft4Var3 = (ft4) this.X;
        ft4Var3.d = ft4Var3.c;
        ft4 ft4Var4 = (ft4) this.Y;
        ft4Var4.d = ft4Var4.c;
        ft4 ft4Var5 = (ft4) this.Z;
        ft4Var5.d = ft4Var5.c;
        ft4 ft4Var6 = (ft4) this.w0;
        ft4Var6.d = ft4Var6.c;
    }

    public yha(a aVar) {
        this.o = new fzd(5, this);
        this.w0 = new ArrayList();
        this.X = aVar;
    }

    public yha(Context context) {
        this.a = context;
        final int i = 0;
        this.b = ez3.O(3, new s16(this) { // from class: i71
            public final /* synthetic */ yha b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        int i2 = bnb.ic_reject_video_call_15;
                        s59 s59Var = km4.y0;
                        Context context2 = (Context) this.b.a;
                        yn6 yn6VarD = rf0.d(s59Var, context2);
                        Drawable drawableB = gq3.b(context2, i2);
                        js.D(drawableB, yn6VarD.i);
                        return drawableB;
                    case 1:
                        int i3 = bnb.ic_reject_audio_call_12;
                        s59 s59Var2 = km4.y0;
                        Context context3 = (Context) this.b.a;
                        yn6 yn6VarD2 = rf0.d(s59Var2, context3);
                        Drawable drawableB2 = gq3.b(context3, i3);
                        js.D(drawableB2, yn6VarD2.i);
                        return drawableB2;
                    case 2:
                        int i4 = bnb.ic_incoming_video_call_15;
                        s59 s59Var3 = km4.y0;
                        Context context4 = (Context) this.b.a;
                        yn6 yn6VarD3 = rf0.d(s59Var3, context4);
                        Drawable drawableB3 = gq3.b(context4, i4);
                        js.D(drawableB3, yn6VarD3.i);
                        return drawableB3;
                    case 3:
                        int i5 = bnb.ic_incoming_audio_call_13;
                        s59 s59Var4 = km4.y0;
                        Context context5 = (Context) this.b.a;
                        yn6 yn6VarD4 = rf0.d(s59Var4, context5);
                        Drawable drawableB4 = gq3.b(context5, i5);
                        js.D(drawableB4, yn6VarD4.i);
                        return drawableB4;
                    case 4:
                        int i6 = bnb.ic_outgoing_video_call_15;
                        s59 s59Var5 = km4.y0;
                        Context context6 = (Context) this.b.a;
                        yn6 yn6VarD5 = rf0.d(s59Var5, context6);
                        Drawable drawableB5 = gq3.b(context6, i6);
                        js.D(drawableB5, yn6VarD5.i);
                        return drawableB5;
                    case 5:
                        int i7 = bnb.ic_outgoing_audio_call_13;
                        s59 s59Var6 = km4.y0;
                        Context context7 = (Context) this.b.a;
                        yn6 yn6VarD6 = rf0.d(s59Var6, context7);
                        Drawable drawableB6 = gq3.b(context7, i7);
                        js.D(drawableB6, yn6VarD6.i);
                        return drawableB6;
                    default:
                        int i8 = bnb.ic_link_16;
                        s59 s59Var7 = km4.y0;
                        Context context8 = (Context) this.b.a;
                        yn6 yn6VarD7 = rf0.d(s59Var7, context8);
                        Drawable drawableB7 = gq3.b(context8, i8);
                        js.D(drawableB7, yn6VarD7.i);
                        return drawableB7;
                }
            }
        });
        final int i2 = 1;
        this.c = ez3.O(3, new s16(this) { // from class: i71
            public final /* synthetic */ yha b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        int i22 = bnb.ic_reject_video_call_15;
                        s59 s59Var = km4.y0;
                        Context context2 = (Context) this.b.a;
                        yn6 yn6VarD = rf0.d(s59Var, context2);
                        Drawable drawableB = gq3.b(context2, i22);
                        js.D(drawableB, yn6VarD.i);
                        return drawableB;
                    case 1:
                        int i3 = bnb.ic_reject_audio_call_12;
                        s59 s59Var2 = km4.y0;
                        Context context3 = (Context) this.b.a;
                        yn6 yn6VarD2 = rf0.d(s59Var2, context3);
                        Drawable drawableB2 = gq3.b(context3, i3);
                        js.D(drawableB2, yn6VarD2.i);
                        return drawableB2;
                    case 2:
                        int i4 = bnb.ic_incoming_video_call_15;
                        s59 s59Var3 = km4.y0;
                        Context context4 = (Context) this.b.a;
                        yn6 yn6VarD3 = rf0.d(s59Var3, context4);
                        Drawable drawableB3 = gq3.b(context4, i4);
                        js.D(drawableB3, yn6VarD3.i);
                        return drawableB3;
                    case 3:
                        int i5 = bnb.ic_incoming_audio_call_13;
                        s59 s59Var4 = km4.y0;
                        Context context5 = (Context) this.b.a;
                        yn6 yn6VarD4 = rf0.d(s59Var4, context5);
                        Drawable drawableB4 = gq3.b(context5, i5);
                        js.D(drawableB4, yn6VarD4.i);
                        return drawableB4;
                    case 4:
                        int i6 = bnb.ic_outgoing_video_call_15;
                        s59 s59Var5 = km4.y0;
                        Context context6 = (Context) this.b.a;
                        yn6 yn6VarD5 = rf0.d(s59Var5, context6);
                        Drawable drawableB5 = gq3.b(context6, i6);
                        js.D(drawableB5, yn6VarD5.i);
                        return drawableB5;
                    case 5:
                        int i7 = bnb.ic_outgoing_audio_call_13;
                        s59 s59Var6 = km4.y0;
                        Context context7 = (Context) this.b.a;
                        yn6 yn6VarD6 = rf0.d(s59Var6, context7);
                        Drawable drawableB6 = gq3.b(context7, i7);
                        js.D(drawableB6, yn6VarD6.i);
                        return drawableB6;
                    default:
                        int i8 = bnb.ic_link_16;
                        s59 s59Var7 = km4.y0;
                        Context context8 = (Context) this.b.a;
                        yn6 yn6VarD7 = rf0.d(s59Var7, context8);
                        Drawable drawableB7 = gq3.b(context8, i8);
                        js.D(drawableB7, yn6VarD7.i);
                        return drawableB7;
                }
            }
        });
        final int i3 = 2;
        this.o = ez3.O(3, new s16(this) { // from class: i71
            public final /* synthetic */ yha b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        int i22 = bnb.ic_reject_video_call_15;
                        s59 s59Var = km4.y0;
                        Context context2 = (Context) this.b.a;
                        yn6 yn6VarD = rf0.d(s59Var, context2);
                        Drawable drawableB = gq3.b(context2, i22);
                        js.D(drawableB, yn6VarD.i);
                        return drawableB;
                    case 1:
                        int i32 = bnb.ic_reject_audio_call_12;
                        s59 s59Var2 = km4.y0;
                        Context context3 = (Context) this.b.a;
                        yn6 yn6VarD2 = rf0.d(s59Var2, context3);
                        Drawable drawableB2 = gq3.b(context3, i32);
                        js.D(drawableB2, yn6VarD2.i);
                        return drawableB2;
                    case 2:
                        int i4 = bnb.ic_incoming_video_call_15;
                        s59 s59Var3 = km4.y0;
                        Context context4 = (Context) this.b.a;
                        yn6 yn6VarD3 = rf0.d(s59Var3, context4);
                        Drawable drawableB3 = gq3.b(context4, i4);
                        js.D(drawableB3, yn6VarD3.i);
                        return drawableB3;
                    case 3:
                        int i5 = bnb.ic_incoming_audio_call_13;
                        s59 s59Var4 = km4.y0;
                        Context context5 = (Context) this.b.a;
                        yn6 yn6VarD4 = rf0.d(s59Var4, context5);
                        Drawable drawableB4 = gq3.b(context5, i5);
                        js.D(drawableB4, yn6VarD4.i);
                        return drawableB4;
                    case 4:
                        int i6 = bnb.ic_outgoing_video_call_15;
                        s59 s59Var5 = km4.y0;
                        Context context6 = (Context) this.b.a;
                        yn6 yn6VarD5 = rf0.d(s59Var5, context6);
                        Drawable drawableB5 = gq3.b(context6, i6);
                        js.D(drawableB5, yn6VarD5.i);
                        return drawableB5;
                    case 5:
                        int i7 = bnb.ic_outgoing_audio_call_13;
                        s59 s59Var6 = km4.y0;
                        Context context7 = (Context) this.b.a;
                        yn6 yn6VarD6 = rf0.d(s59Var6, context7);
                        Drawable drawableB6 = gq3.b(context7, i7);
                        js.D(drawableB6, yn6VarD6.i);
                        return drawableB6;
                    default:
                        int i8 = bnb.ic_link_16;
                        s59 s59Var7 = km4.y0;
                        Context context8 = (Context) this.b.a;
                        yn6 yn6VarD7 = rf0.d(s59Var7, context8);
                        Drawable drawableB7 = gq3.b(context8, i8);
                        js.D(drawableB7, yn6VarD7.i);
                        return drawableB7;
                }
            }
        });
        final int i4 = 3;
        this.X = ez3.O(3, new s16(this) { // from class: i71
            public final /* synthetic */ yha b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        int i22 = bnb.ic_reject_video_call_15;
                        s59 s59Var = km4.y0;
                        Context context2 = (Context) this.b.a;
                        yn6 yn6VarD = rf0.d(s59Var, context2);
                        Drawable drawableB = gq3.b(context2, i22);
                        js.D(drawableB, yn6VarD.i);
                        return drawableB;
                    case 1:
                        int i32 = bnb.ic_reject_audio_call_12;
                        s59 s59Var2 = km4.y0;
                        Context context3 = (Context) this.b.a;
                        yn6 yn6VarD2 = rf0.d(s59Var2, context3);
                        Drawable drawableB2 = gq3.b(context3, i32);
                        js.D(drawableB2, yn6VarD2.i);
                        return drawableB2;
                    case 2:
                        int i42 = bnb.ic_incoming_video_call_15;
                        s59 s59Var3 = km4.y0;
                        Context context4 = (Context) this.b.a;
                        yn6 yn6VarD3 = rf0.d(s59Var3, context4);
                        Drawable drawableB3 = gq3.b(context4, i42);
                        js.D(drawableB3, yn6VarD3.i);
                        return drawableB3;
                    case 3:
                        int i5 = bnb.ic_incoming_audio_call_13;
                        s59 s59Var4 = km4.y0;
                        Context context5 = (Context) this.b.a;
                        yn6 yn6VarD4 = rf0.d(s59Var4, context5);
                        Drawable drawableB4 = gq3.b(context5, i5);
                        js.D(drawableB4, yn6VarD4.i);
                        return drawableB4;
                    case 4:
                        int i6 = bnb.ic_outgoing_video_call_15;
                        s59 s59Var5 = km4.y0;
                        Context context6 = (Context) this.b.a;
                        yn6 yn6VarD5 = rf0.d(s59Var5, context6);
                        Drawable drawableB5 = gq3.b(context6, i6);
                        js.D(drawableB5, yn6VarD5.i);
                        return drawableB5;
                    case 5:
                        int i7 = bnb.ic_outgoing_audio_call_13;
                        s59 s59Var6 = km4.y0;
                        Context context7 = (Context) this.b.a;
                        yn6 yn6VarD6 = rf0.d(s59Var6, context7);
                        Drawable drawableB6 = gq3.b(context7, i7);
                        js.D(drawableB6, yn6VarD6.i);
                        return drawableB6;
                    default:
                        int i8 = bnb.ic_link_16;
                        s59 s59Var7 = km4.y0;
                        Context context8 = (Context) this.b.a;
                        yn6 yn6VarD7 = rf0.d(s59Var7, context8);
                        Drawable drawableB7 = gq3.b(context8, i8);
                        js.D(drawableB7, yn6VarD7.i);
                        return drawableB7;
                }
            }
        });
        final int i5 = 4;
        this.Y = ez3.O(3, new s16(this) { // from class: i71
            public final /* synthetic */ yha b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        int i22 = bnb.ic_reject_video_call_15;
                        s59 s59Var = km4.y0;
                        Context context2 = (Context) this.b.a;
                        yn6 yn6VarD = rf0.d(s59Var, context2);
                        Drawable drawableB = gq3.b(context2, i22);
                        js.D(drawableB, yn6VarD.i);
                        return drawableB;
                    case 1:
                        int i32 = bnb.ic_reject_audio_call_12;
                        s59 s59Var2 = km4.y0;
                        Context context3 = (Context) this.b.a;
                        yn6 yn6VarD2 = rf0.d(s59Var2, context3);
                        Drawable drawableB2 = gq3.b(context3, i32);
                        js.D(drawableB2, yn6VarD2.i);
                        return drawableB2;
                    case 2:
                        int i42 = bnb.ic_incoming_video_call_15;
                        s59 s59Var3 = km4.y0;
                        Context context4 = (Context) this.b.a;
                        yn6 yn6VarD3 = rf0.d(s59Var3, context4);
                        Drawable drawableB3 = gq3.b(context4, i42);
                        js.D(drawableB3, yn6VarD3.i);
                        return drawableB3;
                    case 3:
                        int i52 = bnb.ic_incoming_audio_call_13;
                        s59 s59Var4 = km4.y0;
                        Context context5 = (Context) this.b.a;
                        yn6 yn6VarD4 = rf0.d(s59Var4, context5);
                        Drawable drawableB4 = gq3.b(context5, i52);
                        js.D(drawableB4, yn6VarD4.i);
                        return drawableB4;
                    case 4:
                        int i6 = bnb.ic_outgoing_video_call_15;
                        s59 s59Var5 = km4.y0;
                        Context context6 = (Context) this.b.a;
                        yn6 yn6VarD5 = rf0.d(s59Var5, context6);
                        Drawable drawableB5 = gq3.b(context6, i6);
                        js.D(drawableB5, yn6VarD5.i);
                        return drawableB5;
                    case 5:
                        int i7 = bnb.ic_outgoing_audio_call_13;
                        s59 s59Var6 = km4.y0;
                        Context context7 = (Context) this.b.a;
                        yn6 yn6VarD6 = rf0.d(s59Var6, context7);
                        Drawable drawableB6 = gq3.b(context7, i7);
                        js.D(drawableB6, yn6VarD6.i);
                        return drawableB6;
                    default:
                        int i8 = bnb.ic_link_16;
                        s59 s59Var7 = km4.y0;
                        Context context8 = (Context) this.b.a;
                        yn6 yn6VarD7 = rf0.d(s59Var7, context8);
                        Drawable drawableB7 = gq3.b(context8, i8);
                        js.D(drawableB7, yn6VarD7.i);
                        return drawableB7;
                }
            }
        });
        final int i6 = 5;
        this.Z = ez3.O(3, new s16(this) { // from class: i71
            public final /* synthetic */ yha b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        int i22 = bnb.ic_reject_video_call_15;
                        s59 s59Var = km4.y0;
                        Context context2 = (Context) this.b.a;
                        yn6 yn6VarD = rf0.d(s59Var, context2);
                        Drawable drawableB = gq3.b(context2, i22);
                        js.D(drawableB, yn6VarD.i);
                        return drawableB;
                    case 1:
                        int i32 = bnb.ic_reject_audio_call_12;
                        s59 s59Var2 = km4.y0;
                        Context context3 = (Context) this.b.a;
                        yn6 yn6VarD2 = rf0.d(s59Var2, context3);
                        Drawable drawableB2 = gq3.b(context3, i32);
                        js.D(drawableB2, yn6VarD2.i);
                        return drawableB2;
                    case 2:
                        int i42 = bnb.ic_incoming_video_call_15;
                        s59 s59Var3 = km4.y0;
                        Context context4 = (Context) this.b.a;
                        yn6 yn6VarD3 = rf0.d(s59Var3, context4);
                        Drawable drawableB3 = gq3.b(context4, i42);
                        js.D(drawableB3, yn6VarD3.i);
                        return drawableB3;
                    case 3:
                        int i52 = bnb.ic_incoming_audio_call_13;
                        s59 s59Var4 = km4.y0;
                        Context context5 = (Context) this.b.a;
                        yn6 yn6VarD4 = rf0.d(s59Var4, context5);
                        Drawable drawableB4 = gq3.b(context5, i52);
                        js.D(drawableB4, yn6VarD4.i);
                        return drawableB4;
                    case 4:
                        int i62 = bnb.ic_outgoing_video_call_15;
                        s59 s59Var5 = km4.y0;
                        Context context6 = (Context) this.b.a;
                        yn6 yn6VarD5 = rf0.d(s59Var5, context6);
                        Drawable drawableB5 = gq3.b(context6, i62);
                        js.D(drawableB5, yn6VarD5.i);
                        return drawableB5;
                    case 5:
                        int i7 = bnb.ic_outgoing_audio_call_13;
                        s59 s59Var6 = km4.y0;
                        Context context7 = (Context) this.b.a;
                        yn6 yn6VarD6 = rf0.d(s59Var6, context7);
                        Drawable drawableB6 = gq3.b(context7, i7);
                        js.D(drawableB6, yn6VarD6.i);
                        return drawableB6;
                    default:
                        int i8 = bnb.ic_link_16;
                        s59 s59Var7 = km4.y0;
                        Context context8 = (Context) this.b.a;
                        yn6 yn6VarD7 = rf0.d(s59Var7, context8);
                        Drawable drawableB7 = gq3.b(context8, i8);
                        js.D(drawableB7, yn6VarD7.i);
                        return drawableB7;
                }
            }
        });
        final int i7 = 6;
        this.w0 = ez3.O(3, new s16(this) { // from class: i71
            public final /* synthetic */ yha b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        int i22 = bnb.ic_reject_video_call_15;
                        s59 s59Var = km4.y0;
                        Context context2 = (Context) this.b.a;
                        yn6 yn6VarD = rf0.d(s59Var, context2);
                        Drawable drawableB = gq3.b(context2, i22);
                        js.D(drawableB, yn6VarD.i);
                        return drawableB;
                    case 1:
                        int i32 = bnb.ic_reject_audio_call_12;
                        s59 s59Var2 = km4.y0;
                        Context context3 = (Context) this.b.a;
                        yn6 yn6VarD2 = rf0.d(s59Var2, context3);
                        Drawable drawableB2 = gq3.b(context3, i32);
                        js.D(drawableB2, yn6VarD2.i);
                        return drawableB2;
                    case 2:
                        int i42 = bnb.ic_incoming_video_call_15;
                        s59 s59Var3 = km4.y0;
                        Context context4 = (Context) this.b.a;
                        yn6 yn6VarD3 = rf0.d(s59Var3, context4);
                        Drawable drawableB3 = gq3.b(context4, i42);
                        js.D(drawableB3, yn6VarD3.i);
                        return drawableB3;
                    case 3:
                        int i52 = bnb.ic_incoming_audio_call_13;
                        s59 s59Var4 = km4.y0;
                        Context context5 = (Context) this.b.a;
                        yn6 yn6VarD4 = rf0.d(s59Var4, context5);
                        Drawable drawableB4 = gq3.b(context5, i52);
                        js.D(drawableB4, yn6VarD4.i);
                        return drawableB4;
                    case 4:
                        int i62 = bnb.ic_outgoing_video_call_15;
                        s59 s59Var5 = km4.y0;
                        Context context6 = (Context) this.b.a;
                        yn6 yn6VarD5 = rf0.d(s59Var5, context6);
                        Drawable drawableB5 = gq3.b(context6, i62);
                        js.D(drawableB5, yn6VarD5.i);
                        return drawableB5;
                    case 5:
                        int i72 = bnb.ic_outgoing_audio_call_13;
                        s59 s59Var6 = km4.y0;
                        Context context7 = (Context) this.b.a;
                        yn6 yn6VarD6 = rf0.d(s59Var6, context7);
                        Drawable drawableB6 = gq3.b(context7, i72);
                        js.D(drawableB6, yn6VarD6.i);
                        return drawableB6;
                    default:
                        int i8 = bnb.ic_link_16;
                        s59 s59Var7 = km4.y0;
                        Context context8 = (Context) this.b.a;
                        yn6 yn6VarD7 = rf0.d(s59Var7, context8);
                        Drawable drawableB7 = gq3.b(context8, i8);
                        js.D(drawableB7, yn6VarD7.i);
                        return drawableB7;
                }
            }
        });
    }

    public yha(n62 n62Var, pae paeVar, k3e k3eVar, jp3 jp3Var) {
        this.a = n62Var;
        this.b = paeVar;
        this.c = k3eVar;
        this.o = jp3Var;
    }
}

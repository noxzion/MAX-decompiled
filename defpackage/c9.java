package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.Rating;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import one.me.stickerssettings.stickersscreen.StickersScreen;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class c9 implements yg7, sp3, uw9, of3, xj4, r3e, htd, l7, c1g {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ c9(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        fq0 fq0Var = (fq0) this.b;
        eq0 eq0Var = fq0Var.C0;
        if (eq0Var != null) {
            fq0Var.Y.W.remove(eq0Var);
        }
        eq0 eq0Var2 = new eq0(fq0Var.x0, nsfVar);
        fq0Var.C0 = eq0Var2;
        eq0Var2.e(fq0Var.getWindow());
        BottomSheetBehavior bottomSheetBehavior = fq0Var.Y;
        eq0 eq0Var3 = fq0Var.C0;
        ArrayList arrayList = bottomSheetBehavior.W;
        if (!arrayList.contains(eq0Var3)) {
            arrayList.add(eq0Var3);
        }
        return nsfVar;
    }

    @Override // defpackage.yg7
    public void a(int i, int i2) {
        ((f6c) this.b).n(i, i2);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 6:
                wve wveVar = (wve) obj;
                f02 f02Var = (f02) this.b;
                f02Var.getClass();
                if (wveVar.a()) {
                    String str = wveVar.h.a;
                    long j = f02Var.o;
                    String str2 = f02Var.Z;
                    if (j != 0) {
                        udd.q(str2, "updateChatAvatar");
                        i22 i22VarB = f02Var.b().B(j);
                        if (i22VarB != null) {
                            ((gy9) f02Var.a()).m(f02Var.o, i22VarB.b.a, null, str, f02Var.X);
                        } else {
                            udd.s(str2, "updateChatAvatar: chat not found, chatId=" + j, null);
                        }
                    } else {
                        udd.q(str2, "updateProfileAvatar");
                        ((gy9) f02Var.a()).I(2, 0L, f02Var.X, null, null, str, null, null);
                    }
                    f02Var.s().d(f02Var.b);
                    break;
                }
                break;
            case 23:
                udd.q(((h6e) this.b).b, "Connection restored");
                break;
            default:
                ((yte) this.b).a.setValue((Float) obj);
                break;
        }
    }

    @Override // defpackage.xj4
    public void b() {
        se9 se9Var = ((id9) this.b).y0;
        if (se9Var != null) {
            se9Var.o(new ai0(18));
        }
    }

    @Override // defpackage.xj4
    public void c(int i) {
        id9 id9Var = (id9) this.b;
        id9Var.o.c = 0;
        id9.Z1(id9Var, false, i * 10);
    }

    @Override // defpackage.yg7
    public void d(int i, int i2) {
        ((f6c) this.b).p(i, i2);
    }

    @Override // defpackage.yg7
    public void e(int i, int i2) {
        ((f6c) this.b).a.f(i, i2);
    }

    @Override // defpackage.yg7
    public void f(int i, int i2, Object obj) {
        ((f6c) this.b).o(i, i2, obj);
    }

    public void g(int i, boolean z) {
        ui5 ui5Var = (ui5) this.b;
        if (z) {
            ui5Var.a(i);
        } else {
            ui5Var.getClass();
        }
    }

    @Override // defpackage.r3e
    public Object get() {
        return Boolean.valueOf(((kp) ((ip) ((w4) this.b).c(ip.class))).s());
    }

    public re5 h() {
        ul7 ul7Var = (ul7) this.b;
        String strG = ((Long) ul7Var.a) == null ? " fileSizeLimit" : "";
        if (((Long) ul7Var.b) == null) {
            strG = strG.concat(" durationLimitMillis");
        }
        if (((File) ul7Var.c) == null) {
            strG = hr1.g(strG, " file");
        }
        if (strG.isEmpty()) {
            return new re5(new l90(((Long) ul7Var.a).longValue(), ((Long) ul7Var.b).longValue(), (File) ul7Var.c));
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    public wcd i() {
        wcd wcdVar = (wcd) this.b;
        int i = wcdVar.e;
        int[] iArr = wcdVar.b;
        iArr[0] = i;
        iArr[1] = i;
        iArr[2] = wcdVar.d;
        iArr[3] = i;
        iArr[4] = i;
        float[] fArr = wcdVar.a;
        fArr[0] = 0.0f;
        fArr[1] = 0.25f;
        fArr[2] = 0.5f;
        fArr[3] = 0.75f;
        fArr[4] = 1.0f;
        return wcdVar;
    }

    public void j(String str, Bitmap bitmap) {
        Integer num = (Integer) a88.c.get(str);
        if (num != null && num.intValue() != 2) {
            throw new IllegalArgumentException(wn6.i("The ", str, " key cannot be used to put a Bitmap"));
        }
        ((Bundle) this.b).putParcelable(str, bitmap);
    }

    public void k(long j, String str) {
        Integer num = (Integer) a88.c.get(str);
        if (num != null && num.intValue() != 0) {
            throw new IllegalArgumentException(wn6.i("The ", str, " key cannot be used to put a long"));
        }
        ((Bundle) this.b).putLong(str, j);
    }

    public void l(String str, dyb dybVar) {
        Object obj;
        Integer num = (Integer) a88.c.get(str);
        if (num != null && num.intValue() != 3) {
            throw new IllegalArgumentException(wn6.i("The ", str, " key cannot be used to put a Rating"));
        }
        if (dybVar.c == null) {
            boolean zC = dybVar.c();
            int i = dybVar.a;
            if (zC) {
                boolean z = false;
                float f = dybVar.b;
                switch (i) {
                    case 1:
                        if (i == 1) {
                            z = f == 1.0f;
                        }
                        dybVar.c = Rating.newHeartRating(z);
                        break;
                    case 2:
                        if (i == 2) {
                            z = f == 1.0f;
                        }
                        dybVar.c = Rating.newThumbRating(z);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        dybVar.c = Rating.newStarRating(i, dybVar.b());
                        break;
                    case 6:
                        if (i != 6 || !dybVar.c()) {
                            f = -1.0f;
                        }
                        dybVar.c = Rating.newPercentageRating(f);
                        break;
                    default:
                        obj = null;
                        break;
                }
            } else {
                dybVar.c = Rating.newUnratedRating(i);
            }
            obj = dybVar.c;
        } else {
            obj = dybVar.c;
        }
        ((Bundle) this.b).putParcelable(str, (Parcelable) obj);
    }

    @Override // defpackage.htd
    public void m(ktd ktdVar) {
    }

    @Override // defpackage.c1g
    public Object n() {
        Context context = (Context) ((t4g) ((c1g) this.b)).a.a;
        if (context == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
        rf0.g("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat("AppUpdateListenerRegistry");
        new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS");
        w1g w1gVar = new w1g();
        new HashSet();
        context.getApplicationContext();
        return w1gVar;
    }

    public void o(String str, String str2) {
        Integer num = (Integer) a88.c.get(str);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(wn6.i("The ", str, " key cannot be used to put a String"));
        }
        ((Bundle) this.b).putCharSequence(str, str2);
    }

    public void p(String str, CharSequence charSequence) {
        Integer num = (Integer) a88.c.get(str);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(wn6.i("The ", str, " key cannot be used to put a CharSequence"));
        }
        ((Bundle) this.b).putCharSequence(str, charSequence);
    }

    public void q() {
        xu7 xu7Var = (xu7) this.b;
        xu7Var.getClass();
        try {
            d1g d1gVar = (d1g) xu7Var.a;
            d1gVar.H0(d1gVar.G0(), 1);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public void r() {
        int iMin = ((int) (Math.min(1.0f, Math.max(0.0f, 1.0f)) * 255.0f)) << 24;
        wcd wcdVar = (wcd) this.b;
        wcdVar.e = iMin | (wcdVar.e & 16777215);
    }

    public void s(int i) {
        wcd wcdVar = (wcd) this.b;
        wcdVar.e = (i & 16777215) | (wcdVar.e & (-16777216));
    }

    @Override // defpackage.htd
    public void t(ktd ktdVar) {
        k77[] k77VarArr = StickersScreen.z0;
        StickersScreen stickersScreen = (StickersScreen) this.b;
        boolean z = ((q99) stickersScreen.n0().r().e.a.getValue()).a;
        long j = ktdVar.a;
        if (!z) {
            vwd.c.P1().b(":stickers/preview?sticker_id=" + j, null);
            return;
        }
        w99 w99VarR = stickersScreen.n0().r();
        w99VarR.f.o1(w99VarR, w99.g[0], xs7.D(w99VarR.a, ((n3a) w99VarR.b).a(), ru3.b, new u99(w99VarR, j, null)));
    }

    public void u(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "Given a negative duration: ").toString());
        }
        ((wcd) this.b).o = j;
    }

    public void v(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(wn6.h(i, "Given invalid width: ").toString());
        }
        ((wcd) this.b).f = i;
    }

    public void w(om0 om0Var) {
        f1g f1gVar = ((xu7) this.b).a;
        lhd lhdVar = om0Var.a;
        try {
            if (lhdVar == null) {
                d1g d1gVar = (d1g) f1gVar;
                Parcel parcelG0 = d1gVar.G0();
                u1g.c(parcelG0, null);
                d1gVar.H0(parcelG0, 18);
            } else {
                un6 un6Var = (un6) lhdVar.b;
                d1g d1gVar2 = (d1g) f1gVar;
                Parcel parcelG02 = d1gVar2.G0();
                u1g.c(parcelG02, un6Var);
                d1gVar2.H0(parcelG02, 18);
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public void x(Long l) {
        xu7 xu7Var = (xu7) this.b;
        xu7Var.getClass();
        try {
            f1g f1gVar = xu7Var.a;
            ks9 ks9Var = new ks9(l);
            d1g d1gVar = (d1g) f1gVar;
            Parcel parcelG0 = d1gVar.G0();
            u1g.c(parcelG0, ks9Var);
            d1gVar.H0(parcelG0, 29);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public void y() {
        xu7 xu7Var = (xu7) this.b;
        xu7Var.getClass();
        try {
            d1g d1gVar = (d1g) xu7Var.a;
            Parcel parcelG0 = d1gVar.G0();
            int i = u1g.a;
            parcelG0.writeInt(1);
            d1gVar.H0(parcelG0, 14);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public void z() {
        bq6 bq6Var = (bq6) this.b;
        synchronized (bq6Var.q) {
            try {
                Integer num = (Integer) bq6Var.q.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != bq6Var.H()) {
                    bq6Var.K();
                }
            } finally {
            }
        }
    }

    public c9(File file) {
        this.a = 10;
        ul7 ul7Var = new ul7();
        ul7Var.a = 0L;
        ul7Var.b = 0L;
        e07.o(file, "File can't be null.");
        this.b = ul7Var;
        ul7Var.c = file;
    }

    public c9(int i) {
        Object objH;
        this.a = i;
        switch (i) {
            case 11:
                this.b = null;
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                this.b = new Bundle();
                return;
            case 19:
                this.b = new ui5(0);
                return;
            case 21:
                wcd wcdVar = new wcd();
                this.b = wcdVar;
                wcdVar.l = false;
                return;
            default:
                fc9 fc9VarC = fc9.c();
                this.b = fc9VarC;
                Object objH2 = null;
                try {
                    objH = fc9VarC.h(gde.d0);
                } catch (IllegalArgumentException unused) {
                    objH = null;
                }
                Class cls = (Class) objH;
                if (cls != null && !cls.equals(hv1.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                z80 z80Var = gde.d0;
                fc9 fc9Var = (fc9) this.b;
                fc9Var.j(z80Var, hv1.class);
                try {
                    objH2 = fc9Var.h(gde.c0);
                } catch (IllegalArgumentException unused2) {
                }
                if (objH2 == null) {
                    fc9Var.j(gde.c0, hv1.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }
}

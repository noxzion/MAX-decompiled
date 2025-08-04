package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import java.util.ArrayList;
import java.util.Arrays;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes.dex */
public final class fza {
    public static final fza F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public final long A;
    public final long B;
    public final long C;
    public final spe D;
    public final mpe E;
    public final PlaybackException a;
    public final int b;
    public final n2d c;
    public final jya d;
    public final jya e;
    public final int f;
    public final wxa g;
    public final int h;
    public final boolean i;
    public final vje j;
    public final int k;
    public final r8f l;
    public final z78 m;
    public final float n;
    public final k20 o;
    public final vw3 p;
    public final uf4 q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final int x;
    public final int y;
    public final z78 z;

    static {
        n2d n2dVar = n2d.l;
        jya jyaVar = n2d.k;
        wxa wxaVar = wxa.d;
        r8f r8fVar = r8f.e;
        oje ojeVar = vje.a;
        z78 z78Var = z78.J;
        F = new fza(null, 0, n2dVar, jyaVar, jyaVar, 0, wxaVar, 0, false, r8fVar, ojeVar, 0, z78Var, 1.0f, k20.g, vw3.c, uf4.e, 0, false, false, 1, 0, 1, false, false, z78Var, MultiFileUploader.UPLOAD_NEXT_INTERVAL, 15000L, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS, spe.b, mpe.C);
        int i = oze.a;
        G = Integer.toString(1, 36);
        H = Integer.toString(2, 36);
        I = Integer.toString(3, 36);
        J = Integer.toString(4, 36);
        K = Integer.toString(5, 36);
        L = Integer.toString(6, 36);
        M = Integer.toString(7, 36);
        N = Integer.toString(8, 36);
        O = Integer.toString(9, 36);
        P = Integer.toString(10, 36);
        Q = Integer.toString(11, 36);
        R = Integer.toString(12, 36);
        S = Integer.toString(13, 36);
        T = Integer.toString(14, 36);
        U = Integer.toString(15, 36);
        V = Integer.toString(16, 36);
        W = Integer.toString(17, 36);
        X = Integer.toString(18, 36);
        Y = Integer.toString(19, 36);
        Z = Integer.toString(20, 36);
        a0 = Integer.toString(21, 36);
        b0 = Integer.toString(22, 36);
        c0 = Integer.toString(23, 36);
        d0 = Integer.toString(24, 36);
        e0 = Integer.toString(25, 36);
        f0 = Integer.toString(26, 36);
        g0 = Integer.toString(27, 36);
        h0 = Integer.toString(28, 36);
        i0 = Integer.toString(29, 36);
        j0 = Integer.toString(30, 36);
        k0 = Integer.toString(31, 36);
        l0 = Integer.toString(32, 36);
    }

    public fza(PlaybackException playbackException, int i, n2d n2dVar, jya jyaVar, jya jyaVar2, int i2, wxa wxaVar, int i3, boolean z, r8f r8fVar, vje vjeVar, int i4, z78 z78Var, float f, k20 k20Var, vw3 vw3Var, uf4 uf4Var, int i5, boolean z2, boolean z3, int i6, int i7, int i8, boolean z4, boolean z5, z78 z78Var2, long j, long j2, long j3, spe speVar, mpe mpeVar) {
        this.a = playbackException;
        this.b = i;
        this.c = n2dVar;
        this.d = jyaVar;
        this.e = jyaVar2;
        this.f = i2;
        this.g = wxaVar;
        this.h = i3;
        this.i = z;
        this.l = r8fVar;
        this.j = vjeVar;
        this.k = i4;
        this.m = z78Var;
        this.n = f;
        this.o = k20Var;
        this.p = vw3Var;
        this.q = uf4Var;
        this.r = i5;
        this.s = z2;
        this.t = z3;
        this.u = i6;
        this.x = i7;
        this.y = i8;
        this.v = z4;
        this.w = z5;
        this.z = z78Var2;
        this.A = j;
        this.B = j2;
        this.C = j3;
        this.D = speVar;
        this.E = mpeVar;
    }

    public static fza r(int i, Bundle bundle) {
        PlaybackException playbackException;
        e8c e8cVarV;
        e8c e8cVarV2;
        vje rjeVar;
        e8c e8cVarJ;
        vw3 vw3Var;
        uf4 uf4VarB;
        spe speVar;
        IBinder binder = bundle.getBinder(l0);
        if (binder instanceof eza) {
            return ((eza) binder).c;
        }
        Bundle bundle2 = bundle.getBundle(X);
        if (bundle2 == null) {
            playbackException = null;
        } else {
            String string = bundle2.getString(PlaybackException.Y);
            String string2 = bundle2.getString(PlaybackException.Z);
            String string3 = bundle2.getString(PlaybackException.w0);
            if (!TextUtils.isEmpty(string2)) {
                try {
                    Class<?> cls = Class.forName(string2, true, PlaybackException.class.getClassLoader());
                    remoteException = Throwable.class.isAssignableFrom(cls) ? (Throwable) cls.getConstructor(String.class).newInstance(string3) : null;
                    if (remoteException == null) {
                        remoteException = new RemoteException(string3);
                    }
                } catch (Throwable unused) {
                    remoteException = new RemoteException(string3);
                }
            }
            Throwable th = remoteException;
            int i2 = bundle2.getInt(PlaybackException.o, 1000);
            Bundle bundle3 = bundle2.getBundle(PlaybackException.x0);
            if (bundle3 == null) {
                bundle3 = Bundle.EMPTY;
            }
            playbackException = new PlaybackException(string, th, i2, bundle3, bundle2.getLong(PlaybackException.X, SystemClock.elapsedRealtime()));
        }
        int i3 = bundle.getInt(Z, 0);
        Bundle bundle4 = bundle.getBundle(Y);
        n2d n2dVarB = bundle4 == null ? n2d.l : n2d.b(bundle4);
        Bundle bundle5 = bundle.getBundle(a0);
        jya jyaVarC = bundle5 == null ? n2d.k : jya.c(bundle5);
        Bundle bundle6 = bundle.getBundle(b0);
        jya jyaVarC2 = bundle6 == null ? n2d.k : jya.c(bundle6);
        int i4 = bundle.getInt(c0, 0);
        Bundle bundle7 = bundle.getBundle(G);
        wxa wxaVar = bundle7 == null ? wxa.d : new wxa(bundle7.getFloat(wxa.e, 1.0f), bundle7.getFloat(wxa.f, 1.0f));
        int i5 = bundle.getInt(H, 0);
        boolean z = bundle.getBoolean(I, false);
        Bundle bundle8 = bundle.getBundle(J);
        if (bundle8 == null) {
            rjeVar = vje.a;
        } else {
            kce kceVar = new kce(12);
            IBinder binder2 = bundle8.getBinder(vje.b);
            if (binder2 == null) {
                po5 po5Var = ws6.b;
                e8cVarV = e8c.X;
            } else {
                e8cVarV = gt0.v(kceVar, it0.a(binder2));
            }
            kce kceVar2 = new kce(13);
            IBinder binder3 = bundle8.getBinder(vje.c);
            if (binder3 == null) {
                po5 po5Var2 = ws6.b;
                e8cVarV2 = e8c.X;
            } else {
                e8cVarV2 = gt0.v(kceVar2, it0.a(binder3));
            }
            int[] intArray = bundle8.getIntArray(vje.d);
            if (intArray == null) {
                int i6 = e8cVarV.o;
                int[] iArr = new int[i6];
                for (int i7 = 0; i7 < i6; i7++) {
                    iArr[i7] = i7;
                }
                intArray = iArr;
            }
            rjeVar = new rje(e8cVarV, e8cVarV2, intArray);
        }
        int i8 = bundle.getInt(k0, 0);
        Bundle bundle9 = bundle.getBundle(K);
        r8f r8fVar = bundle9 == null ? r8f.e : new r8f(bundle9.getFloat(r8f.i, 1.0f), bundle9.getInt(r8f.f, 0), bundle9.getInt(r8f.g, 0), bundle9.getInt(r8f.h, 0));
        Bundle bundle10 = bundle.getBundle(L);
        z78 z78VarB = bundle10 == null ? z78.J : z78.b(bundle10);
        float f = bundle.getFloat(M, 1.0f);
        Bundle bundle11 = bundle.getBundle(N);
        k20 k20VarA = bundle11 == null ? k20.g : k20.a(bundle11);
        Bundle bundle12 = bundle.getBundle(d0);
        if (bundle12 == null) {
            vw3Var = vw3.c;
        } else {
            ArrayList parcelableArrayList = bundle12.getParcelableArrayList(vw3.d);
            if (parcelableArrayList == null) {
                e8cVarJ = e8c.X;
            } else {
                ts6 ts6VarI = ws6.i();
                for (int i9 = 0; i9 < parcelableArrayList.size(); i9++) {
                    Bundle bundle13 = (Bundle) parcelableArrayList.get(i9);
                    bundle13.getClass();
                    ts6VarI.a(uw3.a(bundle13));
                }
                e8cVarJ = ts6VarI.j();
            }
            vw3Var = new vw3(bundle12.getLong(vw3.e), e8cVarJ);
        }
        vw3 vw3Var2 = vw3Var;
        Bundle bundle14 = bundle.getBundle(O);
        if (bundle14 == null) {
            uf4VarB = uf4.e;
        } else {
            int i10 = bundle14.getInt(uf4.f, 0);
            int i11 = bundle14.getInt(uf4.g, 0);
            int i12 = bundle14.getInt(uf4.h, 0);
            String string4 = bundle14.getString(uf4.i);
            mu0 mu0Var = new mu0(i10);
            mu0Var.c = i11;
            mu0Var.d = i12;
            oyb.d(i10 != 0 || string4 == null);
            mu0Var.e = string4;
            uf4VarB = mu0Var.b();
        }
        uf4 uf4Var = uf4VarB;
        int i13 = bundle.getInt(P, 0);
        boolean z2 = bundle.getBoolean(Q, false);
        boolean z3 = bundle.getBoolean(R, false);
        int i14 = bundle.getInt(S, 1);
        int i15 = bundle.getInt(T, 0);
        int i16 = bundle.getInt(U, 1);
        boolean z4 = bundle.getBoolean(V, false);
        boolean z5 = bundle.getBoolean(W, false);
        Bundle bundle15 = bundle.getBundle(e0);
        z78 z78VarB2 = bundle15 == null ? z78.J : z78.b(bundle15);
        long j = bundle.getLong(f0, i < 4 ? 0L : MultiFileUploader.UPLOAD_NEXT_INTERVAL);
        long j2 = bundle.getLong(g0, i < 4 ? 0L : 15000L);
        long j3 = bundle.getLong(h0, i >= 4 ? CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS : 0L);
        Bundle bundle16 = bundle.getBundle(j0);
        if (bundle16 == null) {
            speVar = spe.b;
        } else {
            ArrayList parcelableArrayList2 = bundle16.getParcelableArrayList(spe.c);
            speVar = new spe(parcelableArrayList2 == null ? e8c.X : gt0.v(new kce(24), parcelableArrayList2));
        }
        Bundle bundle17 = bundle.getBundle(i0);
        return new fza(playbackException, i3, n2dVarB, jyaVarC, jyaVarC2, i4, wxaVar, i5, z, r8fVar, rjeVar, i8, z78VarB, f, k20VarA, vw3Var2, uf4Var, i13, z2, z3, i14, i15, i16, z4, z5, z78VarB2, j, j2, j3, speVar, bundle17 == null ? mpe.C : mpe.b(bundle17));
    }

    public final fza a(k20 k20Var) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, k20Var, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza b(spe speVar) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, speVar, this.E);
    }

    public final fza c(int i, boolean z) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, i, z, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza d(int i, int i2, boolean z) {
        boolean z2 = this.y == 3 && z && i2 == 0;
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, z, i, i2, this.y, z2, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza e(wxa wxaVar) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, wxaVar, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza f(int i, PlaybackException playbackException) {
        boolean z = i == 3 && this.t && this.x == 0;
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(playbackException, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, i, z, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza g(z78 z78Var) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, z78Var, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza h(jya jyaVar, jya jyaVar2, int i) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, jyaVar, jyaVar2, i, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza i(int i) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, i, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza j(n2d n2dVar) {
        vje vjeVar = this.j;
        oyb.k(vjeVar.q() || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza k(boolean z) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, z, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza l(vje vjeVar) {
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza m(bkb bkbVar, int i) {
        n2d n2dVar = this.c;
        jya jyaVar = n2dVar.a;
        n2d n2dVar2 = new n2d(new jya(jyaVar.a, i, jyaVar.c, jyaVar.d, jyaVar.e, jyaVar.f, jyaVar.g, jyaVar.h, jyaVar.i), n2dVar.b, n2dVar.c, n2dVar.d, n2dVar.e, n2dVar.f, n2dVar.g, n2dVar.h, n2dVar.i, n2dVar.j);
        oyb.k(bkbVar.q() || n2dVar2.a.b < bkbVar.p());
        return new fza(this.a, this.b, n2dVar2, this.d, this.e, this.f, this.g, this.h, this.i, this.l, bkbVar, 0, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza n(vje vjeVar, n2d n2dVar, int i) {
        oyb.k(vjeVar.q() || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, i, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final fza o(mpe mpeVar) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, mpeVar);
    }

    public final fza p(float f) {
        vje vjeVar = this.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = this.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        return new fza(this.a, this.b, n2dVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, vjeVar, this.k, this.m, f, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.fza q(defpackage.eya r41, boolean r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fza.q(eya, boolean, boolean):fza");
    }

    public final l68 s() {
        vje vjeVar = this.j;
        if (vjeVar.q()) {
            return null;
        }
        return vjeVar.n(this.c.a.b, new tje(), 0L).c;
    }

    public final Bundle t(int i) {
        long j;
        long j2;
        int i2;
        Bundle bundle;
        int i3;
        qje qjeVar;
        long j3;
        l68[] l68VarArr;
        Bundle bundleD;
        Bundle bundle2 = new Bundle();
        PlaybackException playbackException = this.a;
        if (playbackException != null) {
            bundle2.putBundle(X, playbackException.c());
        }
        int i4 = this.b;
        if (i4 != 0) {
            bundle2.putInt(Z, i4);
        }
        n2d n2dVar = this.c;
        if (i < 3 || !n2dVar.equals(n2d.l)) {
            bundle2.putBundle(Y, n2dVar.c(i));
        }
        jya jyaVar = this.d;
        if (i < 3 || !n2d.k.a(jyaVar)) {
            bundle2.putBundle(a0, jyaVar.d(i));
        }
        jya jyaVar2 = this.e;
        if (i < 3 || !n2d.k.a(jyaVar2)) {
            bundle2.putBundle(b0, jyaVar2.d(i));
        }
        int i5 = this.f;
        if (i5 != 0) {
            bundle2.putInt(c0, i5);
        }
        wxa wxaVar = wxa.d;
        wxa wxaVar2 = this.g;
        if (!wxaVar2.equals(wxaVar)) {
            Bundle bundle3 = new Bundle();
            bundle3.putFloat(wxa.e, wxaVar2.a);
            bundle3.putFloat(wxa.f, wxaVar2.b);
            bundle2.putBundle(G, bundle3);
        }
        int i6 = this.h;
        if (i6 != 0) {
            bundle2.putInt(H, i6);
        }
        boolean z = this.i;
        if (z) {
            bundle2.putBoolean(I, z);
        }
        oje ojeVar = vje.a;
        vje vjeVar = this.j;
        boolean z2 = false;
        long j4 = 0;
        if (vjeVar.equals(ojeVar)) {
            j = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            int iP = vjeVar.p();
            tje tjeVar = new tje();
            int i7 = 0;
            while (true) {
                j2 = -9223372036854775807L;
                if (i7 >= iP) {
                    break;
                }
                tje tjeVarN = vjeVar.n(i7, tjeVar, j4);
                tjeVarN.getClass();
                Bundle bundle4 = new Bundle();
                if (!l68.g.equals(tjeVarN.c)) {
                    bundle4.putBundle(tje.t, tjeVarN.c.d(false));
                }
                long j5 = tjeVarN.e;
                if (j5 != -9223372036854775807L) {
                    bundle4.putLong(tje.u, j5);
                }
                long j6 = tjeVarN.f;
                if (j6 != -9223372036854775807L) {
                    bundle4.putLong(tje.v, j6);
                }
                long j7 = tjeVarN.g;
                if (j7 != -9223372036854775807L) {
                    bundle4.putLong(tje.w, j7);
                }
                boolean z3 = tjeVarN.h;
                if (z3) {
                    bundle4.putBoolean(tje.x, z3);
                }
                boolean z4 = tjeVarN.i;
                if (z4) {
                    bundle4.putBoolean(tje.y, z4);
                }
                z58 z58Var = tjeVarN.j;
                if (z58Var != null) {
                    bundle4.putBundle(tje.z, z58Var.c());
                }
                boolean z5 = tjeVarN.k;
                if (z5) {
                    bundle4.putBoolean(tje.A, z5);
                }
                long j8 = tjeVarN.l;
                if (j8 != 0) {
                    bundle4.putLong(tje.B, j8);
                }
                long j9 = tjeVarN.m;
                if (j9 != -9223372036854775807L) {
                    bundle4.putLong(tje.C, j9);
                }
                int i8 = tjeVarN.n;
                if (i8 != 0) {
                    bundle4.putInt(tje.D, i8);
                }
                int i9 = tjeVarN.o;
                if (i9 != 0) {
                    bundle4.putInt(tje.E, i9);
                }
                long j10 = tjeVarN.p;
                if (j10 != 0) {
                    bundle4.putLong(tje.F, j10);
                }
                arrayList.add(bundle4);
                i7++;
                j4 = 0;
            }
            ArrayList arrayList2 = new ArrayList();
            int i10 = vjeVar.i();
            qje qjeVar2 = new qje();
            int i11 = 0;
            while (i11 < i10) {
                qje qjeVarG = vjeVar.g(i11, qjeVar2, z2);
                qjeVarG.getClass();
                Bundle bundle5 = new Bundle();
                int i12 = qjeVarG.c;
                if (i12 != 0) {
                    bundle5.putInt(qje.h, i12);
                }
                int i13 = i10;
                qje qjeVar3 = qjeVar2;
                long j11 = qjeVarG.d;
                if (j11 != j2) {
                    bundle5.putLong(qje.i, j11);
                }
                long j12 = qjeVarG.e;
                if (j12 != 0) {
                    bundle5.putLong(qje.j, j12);
                }
                boolean z6 = qjeVarG.f;
                if (z6) {
                    bundle5.putBoolean(qje.k, z6);
                }
                if (qjeVarG.g.equals(w8.g)) {
                    bundle = bundle2;
                    i3 = i13;
                    qjeVar = qjeVar3;
                    j3 = -9223372036854775807L;
                } else {
                    w8 w8Var = qjeVarG.g;
                    w8Var.getClass();
                    Bundle bundle6 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    u8[] u8VarArr = w8Var.f;
                    int length = u8VarArr.length;
                    i3 = i13;
                    int i14 = 0;
                    while (i14 < length) {
                        int i15 = length;
                        u8 u8Var = u8VarArr[i14];
                        u8Var.getClass();
                        u8[] u8VarArr2 = u8VarArr;
                        Bundle bundle7 = new Bundle();
                        qje qjeVar4 = qjeVar3;
                        bundle7.putLong(u8.j, u8Var.a);
                        bundle7.putInt(u8.k, u8Var.b);
                        bundle7.putInt(u8.q, u8Var.c);
                        bundle7.putParcelableArrayList(u8.l, new ArrayList<>(Arrays.asList(u8Var.d)));
                        ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                        l68[] l68VarArr2 = u8Var.e;
                        int length2 = l68VarArr2.length;
                        Bundle bundle8 = bundle2;
                        int i16 = 0;
                        while (i16 < length2) {
                            int i17 = length2;
                            l68 l68Var = l68VarArr2[i16];
                            if (l68Var == null) {
                                bundleD = null;
                                l68VarArr = l68VarArr2;
                            } else {
                                l68VarArr = l68VarArr2;
                                bundleD = l68Var.d(true);
                            }
                            arrayList4.add(bundleD);
                            i16++;
                            length2 = i17;
                            l68VarArr2 = l68VarArr;
                        }
                        bundle7.putParcelableArrayList(u8.r, arrayList4);
                        bundle7.putIntArray(u8.m, u8Var.f);
                        bundle7.putLongArray(u8.n, u8Var.g);
                        bundle7.putLong(u8.o, u8Var.h);
                        bundle7.putBoolean(u8.p, u8Var.i);
                        arrayList3.add(bundle7);
                        i14++;
                        length = i15;
                        u8VarArr = u8VarArr2;
                        qjeVar3 = qjeVar4;
                        bundle2 = bundle8;
                    }
                    bundle = bundle2;
                    qjeVar = qjeVar3;
                    if (!arrayList3.isEmpty()) {
                        bundle6.putParcelableArrayList(w8.i, arrayList3);
                    }
                    long j13 = w8Var.c;
                    if (j13 != 0) {
                        bundle6.putLong(w8.j, j13);
                    }
                    long j14 = w8Var.d;
                    j3 = -9223372036854775807L;
                    if (j14 != -9223372036854775807L) {
                        bundle6.putLong(w8.k, j14);
                    }
                    int i18 = w8Var.e;
                    if (i18 != 0) {
                        bundle6.putInt(w8.l, i18);
                    }
                    bundle5.putBundle(qje.l, bundle6);
                }
                arrayList2.add(bundle5);
                i11++;
                j2 = j3;
                i10 = i3;
                qjeVar2 = qjeVar;
                bundle2 = bundle;
                z2 = false;
            }
            Bundle bundle9 = bundle2;
            j = 0;
            int[] iArr = new int[iP];
            boolean z7 = true;
            if (iP > 0) {
                i2 = 0;
                iArr[0] = vjeVar.a(true);
            } else {
                i2 = 0;
            }
            int i19 = 1;
            while (i19 < iP) {
                iArr[i19] = vjeVar.e(iArr[i19 - 1], i2, z7);
                i19++;
                z7 = true;
                i2 = 0;
            }
            Bundle bundle10 = new Bundle();
            bundle10.putBinder(vje.b, new it0(arrayList));
            bundle10.putBinder(vje.c, new it0(arrayList2));
            bundle10.putIntArray(vje.d, iArr);
            bundle2 = bundle9;
            bundle2.putBundle(J, bundle10);
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle2.putInt(k0, i20);
        }
        r8f r8fVar = r8f.e;
        r8f r8fVar2 = this.l;
        if (!r8fVar2.equals(r8fVar)) {
            Bundle bundle11 = new Bundle();
            bundle11.putInt(r8f.f, r8fVar2.a);
            bundle11.putInt(r8f.g, r8fVar2.b);
            bundle11.putInt(r8f.h, r8fVar2.c);
            bundle11.putFloat(r8f.i, r8fVar2.d);
            bundle2.putBundle(K, bundle11);
        }
        z78 z78Var = z78.J;
        z78 z78Var2 = this.m;
        if (!z78Var2.equals(z78Var)) {
            bundle2.putBundle(L, z78Var2.c());
        }
        float f = this.n;
        if (f != 1.0f) {
            bundle2.putFloat(M, f);
        }
        k20 k20Var = k20.g;
        k20 k20Var2 = this.o;
        if (!k20Var2.equals(k20Var)) {
            bundle2.putBundle(N, k20Var2.c());
        }
        vw3 vw3Var = vw3.c;
        vw3 vw3Var2 = this.p;
        if (!vw3Var2.equals(vw3Var)) {
            Bundle bundle12 = new Bundle();
            ts6 ts6VarI = ws6.i();
            int i21 = 0;
            while (true) {
                ws6 ws6Var = vw3Var2.a;
                if (i21 >= ws6Var.size()) {
                    break;
                }
                if (((uw3) ws6Var.get(i21)).d == null) {
                    ts6VarI.a((uw3) ws6Var.get(i21));
                }
                i21++;
            }
            e8c e8cVarJ = ts6VarI.j();
            ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(e8cVarJ.o);
            po5 po5VarListIterator = e8cVarJ.listIterator(0);
            while (po5VarListIterator.hasNext()) {
                uw3 uw3Var = (uw3) po5VarListIterator.next();
                Bundle bundleB = uw3Var.b();
                Bitmap bitmap = uw3Var.d;
                if (bitmap != null) {
                    bundleB.putParcelable(uw3.v, bitmap);
                }
                arrayList5.add(bundleB);
            }
            bundle12.putParcelableArrayList(vw3.d, arrayList5);
            bundle12.putLong(vw3.e, vw3Var2.b);
            bundle2.putBundle(d0, bundle12);
        }
        uf4 uf4Var = uf4.e;
        uf4 uf4Var2 = this.q;
        if (!uf4Var2.equals(uf4Var)) {
            Bundle bundle13 = new Bundle();
            int i22 = uf4Var2.a;
            if (i22 != 0) {
                bundle13.putInt(uf4.f, i22);
            }
            int i23 = uf4Var2.b;
            if (i23 != 0) {
                bundle13.putInt(uf4.g, i23);
            }
            int i24 = uf4Var2.c;
            if (i24 != 0) {
                bundle13.putInt(uf4.h, i24);
            }
            String str = uf4Var2.d;
            if (str != null) {
                bundle13.putString(uf4.i, str);
            }
            bundle2.putBundle(O, bundle13);
        }
        int i25 = this.r;
        if (i25 != 0) {
            bundle2.putInt(P, i25);
        }
        boolean z8 = this.s;
        if (z8) {
            bundle2.putBoolean(Q, z8);
        }
        boolean z9 = this.t;
        if (z9) {
            bundle2.putBoolean(R, z9);
        }
        int i26 = this.u;
        if (i26 != 1) {
            bundle2.putInt(S, i26);
        }
        int i27 = this.x;
        if (i27 != 0) {
            bundle2.putInt(T, i27);
        }
        int i28 = this.y;
        if (i28 != 1) {
            bundle2.putInt(U, i28);
        }
        boolean z10 = this.v;
        if (z10) {
            bundle2.putBoolean(V, z10);
        }
        boolean z11 = this.w;
        if (z11) {
            bundle2.putBoolean(W, z11);
        }
        z78 z78Var3 = z78.J;
        z78 z78Var4 = this.z;
        if (!z78Var4.equals(z78Var3)) {
            bundle2.putBundle(e0, z78Var4.c());
        }
        long j15 = i < 6 ? j : MultiFileUploader.UPLOAD_NEXT_INTERVAL;
        long j16 = this.A;
        if (j16 != j15) {
            bundle2.putLong(f0, j16);
        }
        long j17 = i < 6 ? j : 15000L;
        long j18 = this.B;
        if (j18 != j17) {
            bundle2.putLong(g0, j18);
        }
        long j19 = i < 6 ? j : CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS;
        long j20 = this.C;
        if (j20 != j19) {
            bundle2.putLong(h0, j20);
        }
        spe speVar = spe.b;
        spe speVar2 = this.D;
        if (!speVar2.equals(speVar)) {
            Bundle bundle14 = new Bundle();
            bundle14.putParcelableArrayList(spe.c, gt0.M(speVar2.a, new kce(23)));
            bundle2.putBundle(j0, bundle14);
        }
        mpe mpeVar = mpe.C;
        mpe mpeVar2 = this.E;
        if (!mpeVar2.equals(mpeVar)) {
            bundle2.putBundle(i0, mpeVar2.c());
        }
        return bundle2;
    }
}

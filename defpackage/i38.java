package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlaybackException;

/* loaded from: classes.dex */
public final class i38 implements Handler.Callback {
    public final /* synthetic */ int a = 0;
    public final Handler b;
    public final /* synthetic */ Object c;

    public i38(j38 j38Var, i28 i28Var) {
        this.c = j38Var;
        Handler handlerM = mze.m(this);
        this.b = handlerM;
        i28Var.n(this, handlerM);
    }

    public void a(long j) {
        Surface surface;
        k38 k38Var = (k38) this.c;
        if (this != k38Var.y2 || k38Var.a1 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            k38Var.N1 = true;
            return;
        }
        try {
            k38Var.y0(j);
            k38Var.E0(k38Var.t2);
            k38Var.P1.f++;
            n4f n4fVar = k38Var.Z1;
            boolean z = n4fVar.e != 3;
            n4fVar.e = 3;
            n4fVar.l.getClass();
            n4fVar.g = oze.S(SystemClock.elapsedRealtime());
            if (z && (surface = k38Var.h2) != null) {
                v4b v4bVar = k38Var.W1;
                Handler handler = (Handler) v4bVar.b;
                if (handler != null) {
                    handler.post(new v82(v4bVar, surface, SystemClock.elapsedRealtime(), 8));
                }
                k38Var.k2 = true;
            }
            k38Var.g0(j);
        } catch (ExoPlaybackException e) {
            k38Var.O1 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                if (message.what != 0) {
                    break;
                } else {
                    int i = message.arg1;
                    int i2 = message.arg2;
                    int i3 = mze.a;
                    long j = (i2 & 4294967295L) | ((i & 4294967295L) << 32);
                    j38 j38Var = (j38) this.c;
                    if (this == j38Var.B2) {
                        if (j == Long.MAX_VALUE) {
                            j38Var.N1 = true;
                            break;
                        } else {
                            try {
                                j38Var.q0(j);
                                j38Var.y0();
                                j38Var.P1.f++;
                                j38Var.x0();
                                j38Var.a0(j);
                                break;
                            } catch (com.google.android.exoplayer2.ExoPlaybackException e) {
                                j38Var.O1 = e;
                                return true;
                            }
                        }
                    }
                }
                break;
            default:
                if (message.what == 0) {
                    int i4 = message.arg1;
                    int i5 = message.arg2;
                    int i6 = oze.a;
                    a((i5 & 4294967295L) | ((i4 & 4294967295L) << 32));
                    break;
                } else {
                    break;
                }
        }
        return true;
    }

    public i38(k38 k38Var, j28 j28Var) {
        this.c = k38Var;
        Handler handlerO = oze.o(this);
        this.b = handlerO;
        j28Var.p(this, handlerO);
    }
}

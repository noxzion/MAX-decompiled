package defpackage;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;

/* loaded from: classes.dex */
public final /* synthetic */ class bx implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Handler.Callback c;

    public /* synthetic */ bx(Object obj, Handler.Callback callback, int i) {
        this.a = i;
        this.b = obj;
        this.c = callback;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        switch (this.a) {
            case 0:
                ((dx) this.b).getClass();
                i38 i38Var = (i38) this.c;
                i38Var.getClass();
                if (mze.a < 30) {
                    Handler handler = i38Var.b;
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    break;
                } else {
                    j38 j38Var = (j38) i38Var.c;
                    if (i38Var == j38Var.B2) {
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
                            } catch (ExoPlaybackException e) {
                                j38Var.O1 = e;
                                return;
                            }
                        }
                    }
                }
                break;
            case 1:
                ((ex) this.b).getClass();
                i38 i38Var2 = (i38) this.c;
                i38Var2.getClass();
                if (oze.a >= 30) {
                    i38Var2.a(j);
                    break;
                } else {
                    Handler handler2 = i38Var2.b;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    break;
                }
            case 2:
                ((w4g) this.b).getClass();
                i38 i38Var3 = (i38) this.c;
                i38Var3.getClass();
                if (mze.a < 30) {
                    Handler handler3 = i38Var3.b;
                    handler3.sendMessageAtFrontOfQueue(Message.obtain(handler3, 0, (int) (j >> 32), (int) j));
                    break;
                } else {
                    j38 j38Var2 = (j38) i38Var3.c;
                    if (i38Var3 == j38Var2.B2) {
                        if (j == Long.MAX_VALUE) {
                            j38Var2.N1 = true;
                            break;
                        } else {
                            try {
                                j38Var2.q0(j);
                                j38Var2.y0();
                                j38Var2.P1.f++;
                                j38Var2.x0();
                                j38Var2.a0(j);
                                break;
                            } catch (ExoPlaybackException e2) {
                                j38Var2.O1 = e2;
                                return;
                            }
                        }
                    }
                }
                break;
            default:
                ((jj7) this.b).getClass();
                i38 i38Var4 = (i38) this.c;
                i38Var4.getClass();
                if (oze.a >= 30) {
                    i38Var4.a(j);
                    break;
                } else {
                    Handler handler4 = i38Var4.b;
                    handler4.sendMessageAtFrontOfQueue(Message.obtain(handler4, 0, (int) (j >> 32), (int) j));
                    break;
                }
        }
    }
}

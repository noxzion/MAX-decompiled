package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class pf implements Drawable.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((sf) this.b).invalidateSelf();
                break;
            case 1:
                Drawable.Callback callback = ((zj) this.b).getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(drawable);
                    break;
                }
                break;
            case 2:
                ((az9) this.b).invalidateSelf();
                break;
            case 3:
                boolean zIsCurrentThread = Looper.getMainLooper().isCurrentThread();
                jca jcaVar = (jca) this.b;
                if (!zIsCurrentThread) {
                    Handler handler = jcaVar.getHandler();
                    if (handler == null) {
                        jcaVar.post(new ica(jcaVar, 1));
                        break;
                    } else {
                        handler.postAtFrontOfQueue(new ica(jcaVar, 0));
                        break;
                    }
                } else {
                    jcaVar.invalidate();
                    break;
                }
            default:
                ((gye) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((sf) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                Drawable.Callback callback = ((zj) this.b).getCallback();
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 2:
                ((az9) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((jca) this.b).postDelayed(runnable, j);
                break;
            default:
                ((gye) this.b).scheduleSelf(runnable, j);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.a) {
            case 0:
                ((sf) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                Drawable.Callback callback = ((zj) this.b).getCallback();
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 2:
                ((az9) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                boolean zIsCurrentThread = Looper.getMainLooper().isCurrentThread();
                jca jcaVar = (jca) this.b;
                if (!zIsCurrentThread) {
                    Handler handler = jcaVar.getHandler();
                    if (handler == null) {
                        jcaVar.post(new p36(jcaVar, 16, runnable));
                        break;
                    } else {
                        handler.postAtFrontOfQueue(new q36(jcaVar, 13, runnable));
                        break;
                    }
                } else {
                    jcaVar.removeCallbacks(runnable);
                    break;
                }
            default:
                ((gye) this.b).unscheduleSelf(runnable);
                break;
        }
    }
}

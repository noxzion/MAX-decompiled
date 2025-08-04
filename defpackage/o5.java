package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Animatable;
import android.os.Handler;
import android.os.Looper;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import one.me.sdk.zoom.ZoomableDraweeView;
import ru.ok.messages.views.ActAvatarCrop;

/* loaded from: classes2.dex */
public final class o5 extends dh0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o5(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.dh0, defpackage.bs3
    public final void a(String str, oq6 oq6Var, Animatable animatable) {
        switch (this.b) {
            case 0:
                Point point = new Point(oq6Var.getWidth(), oq6Var.getHeight());
                ActAvatarCrop actAvatarCrop = (ActAvatarCrop) this.c;
                actAvatarCrop.e1 = point;
                actAvatarCrop.d1.setEnabled(true);
                break;
            case 1:
                ((az9) this.c).invalidateSelf();
                break;
            case 2:
                boolean zIsCurrentThread = Looper.getMainLooper().isCurrentThread();
                mz9 mz9Var = (mz9) this.c;
                if (!zIsCurrentThread) {
                    Handler handler = mz9Var.getHandler();
                    if (handler == null) {
                        mz9Var.post(new hz9(mz9Var, 1));
                        break;
                    } else {
                        handler.postAtFrontOfQueue(new hz9(mz9Var, 0));
                        break;
                    }
                } else {
                    s16 s16Var = mz9Var.G0;
                    if (s16Var != null) {
                        s16Var.invoke();
                    }
                    mz9Var.invalidate();
                    break;
                }
            case 3:
                boolean zIsCurrentThread2 = Looper.getMainLooper().isCurrentThread();
                OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) this.c;
                if (!zIsCurrentThread2) {
                    Handler handler2 = oneMeDraweeView.getHandler();
                    if (handler2 == null) {
                        oneMeDraweeView.post(new m4a(oneMeDraweeView, str, oq6Var, animatable, 1));
                        break;
                    } else {
                        handler2.postAtFrontOfQueue(new m4a(oneMeDraweeView, str, oq6Var, animatable, 0));
                        break;
                    }
                } else {
                    oneMeDraweeView.p(oq6Var, animatable);
                    oneMeDraweeView.requestLayout();
                    oneMeDraweeView.invalidate();
                    break;
                }
            case 4:
                ((gye) this.c).invalidateSelf();
                break;
            default:
                ek8.T((ZoomableDraweeView) this.c, new zbe(this, 26, oq6Var));
                break;
        }
    }

    @Override // defpackage.dh0, defpackage.bs3
    public void d(String str, Throwable th) {
        switch (this.b) {
            case 1:
                udd.T(((az9) this.c).c, "Failed to load image. ID: " + str + ". Exception: " + th, new Object[0]);
                break;
            case 2:
                mz9 mz9Var = (mz9) this.c;
                udd.S(mz9Var.a, "Failed to load image. ID: " + str, th);
                mz9Var.postInvalidate();
                break;
            case 3:
                OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) this.c;
                udd.T(oneMeDraweeView.B0, "Failed to load image. ID: " + str + ". Exception: " + th, new Object[0]);
                if (!Looper.getMainLooper().isCurrentThread()) {
                    Handler handler = oneMeDraweeView.getHandler();
                    if (handler == null) {
                        oneMeDraweeView.post(new l4a(oneMeDraweeView, 1));
                        break;
                    } else {
                        handler.postAtFrontOfQueue(new l4a(oneMeDraweeView, 0));
                        break;
                    }
                } else {
                    oneMeDraweeView.requestLayout();
                    oneMeDraweeView.invalidate();
                    break;
                }
            case 4:
                u16 u16Var = ((gye) this.c).c;
                if (u16Var != null) {
                    u16Var.invoke(th);
                    break;
                }
                break;
            case 5:
                ek8.T((ZoomableDraweeView) this.c, new zbe(this, 27, th));
                break;
        }
    }

    @Override // defpackage.dh0, defpackage.bs3
    public void g(String str) {
        switch (this.b) {
            case 5:
                ZoomableDraweeView zoomableDraweeView = (ZoomableDraweeView) this.c;
                ek8.T(zoomableDraweeView, new cwf(zoomableDraweeView, 1));
                break;
        }
    }

    @Override // defpackage.dh0, defpackage.bs3
    public void h(String str, oq6 oq6Var) {
        switch (this.b) {
            case 1:
                ((az9) this.c).invalidateSelf();
                break;
            case 2:
                ((mz9) this.c).postInvalidate();
                break;
            case 3:
                boolean zIsCurrentThread = Looper.getMainLooper().isCurrentThread();
                OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) this.c;
                if (!zIsCurrentThread) {
                    Handler handler = oneMeDraweeView.getHandler();
                    if (handler == null) {
                        oneMeDraweeView.post(new l4a(oneMeDraweeView, 3));
                        break;
                    } else {
                        handler.postAtFrontOfQueue(new l4a(oneMeDraweeView, 2));
                        break;
                    }
                } else {
                    oneMeDraweeView.requestLayout();
                    oneMeDraweeView.invalidate();
                    break;
                }
            case 5:
                ZoomableDraweeView zoomableDraweeView = (ZoomableDraweeView) this.c;
                zoomableDraweeView.removeCallbacks(zoomableDraweeView.F0);
                ek8.T(zoomableDraweeView, zoomableDraweeView.F0);
                break;
        }
    }
}

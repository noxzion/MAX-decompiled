package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public class z59 extends Handler {
    public final /* synthetic */ int a;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        CountDownLatch countDownLatch;
        switch (this.a) {
            case 0:
                y59 y59Var = (y59) message.obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        return;
                    }
                    y59Var.a.getClass();
                    return;
                }
                ww wwVar = y59Var.a;
                Object obj = y59Var.b[0];
                if (wwVar.o.get()) {
                    countDownLatch = wwVar.Y;
                    try {
                        l2g l2gVar = wwVar.Z;
                        if (l2gVar.i == wwVar) {
                            SystemClock.uptimeMillis();
                            l2gVar.i = null;
                            l2gVar.b();
                        }
                        countDownLatch.countDown();
                    } finally {
                        countDownLatch.countDown();
                    }
                } else {
                    try {
                        l2g l2gVar2 = wwVar.Z;
                        if (l2gVar2.h != wwVar) {
                            if (l2gVar2.i == wwVar) {
                                SystemClock.uptimeMillis();
                                l2gVar2.i = null;
                                l2gVar2.b();
                            }
                        } else if (!l2gVar2.d) {
                            SystemClock.uptimeMillis();
                            l2gVar2.h = null;
                            mj7 mj7Var = l2gVar2.b;
                            if (mj7Var != null) {
                                if (Looper.myLooper() == Looper.getMainLooper()) {
                                    mj7Var.k(obj);
                                } else {
                                    mj7Var.i(obj);
                                }
                            }
                        }
                    } finally {
                        countDownLatch = wwVar.Y;
                    }
                }
                wwVar.c = 3;
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z59(Looper looper, int i, boolean z) {
        super(looper);
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z59(Looper looper, Handler.Callback callback, int i) {
        super(looper, callback);
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z59(Looper looper, int i) {
        super(looper);
        this.a = i;
        switch (i) {
            case 5:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }
}

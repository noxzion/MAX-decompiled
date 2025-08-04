package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class mh4 implements Executor {
    public static volatile mh4 b;
    public final /* synthetic */ int a;
    public static final /* synthetic */ mh4 c = new mh4(1);
    public static final /* synthetic */ mh4 o = new mh4(2);
    public static final /* synthetic */ mh4 X = new mh4(7);

    public /* synthetic */ mh4(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                new Handler(Looper.getMainLooper()).post(runnable);
                break;
            case 4:
                new Thread(runnable).start();
                break;
            case 5:
                runnable.run();
                break;
            case 6:
                runnable.run();
                break;
            case 7:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}

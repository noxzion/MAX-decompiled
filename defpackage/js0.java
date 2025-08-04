package defpackage;

import androidx.camera.video.internal.audio.AudioStream$AudioStreamException;

/* loaded from: classes.dex */
public final /* synthetic */ class js0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ls0 b;

    public /* synthetic */ js0(ls0 ls0Var, int i) {
        this.a = i;
        this.b = ls0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ls0 ls0Var = this.b;
        switch (i) {
            case 0:
                ls0Var.k.set(false);
                ls0Var.g.stop();
                synchronized (ls0Var.e) {
                    ls0Var.f = null;
                    ls0Var.c.clear();
                }
                return;
            case 1:
                ls0Var.getClass();
                try {
                    ls0Var.g.start();
                    if (ls0Var.k.getAndSet(true)) {
                        return;
                    }
                    ls0Var.c();
                    return;
                } catch (AudioStream$AudioStreamException e) {
                    throw new RuntimeException(e);
                }
            case 2:
                ls0Var.c();
                return;
            default:
                ls0Var.k.set(false);
                ls0Var.g.release();
                synchronized (ls0Var.e) {
                    ls0Var.f = null;
                    ls0Var.c.clear();
                }
                return;
        }
    }
}

package defpackage;

/* loaded from: classes2.dex */
public final class sda extends Thread {
    public final /* synthetic */ int a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sda(int i, Object obj) {
        super("ExoPlayer:SimpleDecoder");
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                eie eieVar = (eie) this.b;
                if (eieVar != null) {
                    eieVar.a(getPriority());
                }
                super.run();
                return;
            case 1:
                ahd ahdVar = (ahd) this.b;
                ahdVar.getClass();
                do {
                    try {
                    } catch (InterruptedException e) {
                        throw new IllegalStateException(e);
                    }
                } while (ahdVar.f());
                return;
            case 2:
                qm0 qm0Var = (qm0) this.b;
                qm0Var.getClass();
                do {
                    try {
                    } catch (InterruptedException e2) {
                        throw new IllegalStateException(e2);
                    }
                } while (qm0Var.j());
                return;
            default:
                ((s16) this.b).invoke();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sda(String str, Runnable runnable) {
        super(runnable, str);
        this.a = 0;
    }

    public sda(s16 s16Var) {
        this.a = 3;
        this.b = s16Var;
    }
}

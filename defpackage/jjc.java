package defpackage;

/* loaded from: classes.dex */
public abstract class jjc extends r37 {
    @Override // defpackage.r37
    public m37 dequeueWork() {
        l37 l37VarRemove = null;
        try {
            k37 k37Var = this.mJobImpl;
            if (k37Var != null) {
                return k37Var.b();
            }
            synchronized (this.mCompatQueue) {
                try {
                    if (this.mCompatQueue.size() > 0) {
                        l37VarRemove = this.mCompatQueue.remove(0);
                    }
                } finally {
                }
            }
            return l37VarRemove;
        } catch (SecurityException e) {
            e.printStackTrace();
            return l37VarRemove;
        }
    }

    @Override // defpackage.r37, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mJobImpl = new o37(this, 1);
    }
}

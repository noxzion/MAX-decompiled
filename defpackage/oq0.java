package defpackage;

/* loaded from: classes2.dex */
public abstract class oq0 {
    public boolean canRepeat() {
        return true;
    }

    public dl intoParam(String str) {
        return intoParam(new xzd(str));
    }

    public boolean isSupplied() {
        return false;
    }

    public boolean shouldPost() {
        return false;
    }

    public boolean shouldSkipParam() {
        return false;
    }

    public abstract void write(t67 t67Var);

    public final dl intoParam(mq0 mq0Var) {
        return new nq0(mq0Var, this);
    }
}

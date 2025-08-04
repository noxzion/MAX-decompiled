package defpackage;

/* loaded from: classes.dex */
public abstract class w26 extends mn1 implements v26, y67 {
    private final int arity;
    private final int flags;

    public w26(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // defpackage.mn1
    public v67 computeReflected() {
        m7c.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w26) {
            w26 w26Var = (w26) obj;
            return getName().equals(w26Var.getName()) && getSignature().equals(w26Var.getSignature()) && this.flags == w26Var.flags && this.arity == w26Var.arity && hhd.f(getBoundReceiver(), w26Var.getBoundReceiver()) && hhd.f(getOwner(), w26Var.getOwner());
        }
        if (obj instanceof y67) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.v26
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.y67
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.y67
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.y67
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.y67
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.mn1, defpackage.v67
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        v67 v67VarCompute = compute();
        if (v67VarCompute != this) {
            return v67VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // defpackage.mn1
    public y67 getReflected() {
        v67 v67VarCompute = compute();
        if (v67VarCompute != this) {
            return (y67) v67VarCompute;
        }
        throw new uu3("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}

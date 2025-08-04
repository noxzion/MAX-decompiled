package defpackage;

/* loaded from: classes.dex */
public abstract class lhb extends mn1 implements k77 {
    private final boolean syntheticJavaProperty;

    public lhb(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }

    @Override // defpackage.mn1
    public v67 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lhb) {
            lhb lhbVar = (lhb) obj;
            return getOwner().equals(lhbVar.getOwner()) && getName().equals(lhbVar.getName()) && getSignature().equals(lhbVar.getSignature()) && hhd.f(getBoundReceiver(), lhbVar.getBoundReceiver());
        }
        if (obj instanceof k77) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.k77
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.k77
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        v67 v67VarCompute = compute();
        if (v67VarCompute != this) {
            return v67VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // defpackage.mn1
    public k77 getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        v67 v67VarCompute = compute();
        if (v67VarCompute != this) {
            return (k77) v67VarCompute;
        }
        throw new uu3("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}

package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class mn1 implements v67, Serializable {
    public static final Object NO_RECEIVER = ln1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient v67 reflected;
    private final String signature;

    public mn1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.v67
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.v67
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public v67 compute() {
        v67 v67Var = this.reflected;
        if (v67Var != null) {
            return v67Var;
        }
        v67 v67VarComputeReflected = computeReflected();
        this.reflected = v67VarComputeReflected;
        return v67VarComputeReflected;
    }

    public abstract v67 computeReflected();

    @Override // defpackage.u67
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.v67
    public String getName() {
        return this.name;
    }

    public x67 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return m7c.a(cls);
        }
        m7c.a.getClass();
        return new jia(cls);
    }

    @Override // defpackage.v67
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract v67 getReflected();

    @Override // defpackage.v67
    public n77 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.v67
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.v67
    public o77 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.v67
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.v67
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.v67
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.v67
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}

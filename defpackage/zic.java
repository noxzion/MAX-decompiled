package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zic extends er3 implements rj5 {
    public final hu3 X;
    public final int Y;
    public hu3 Z;
    public final rj5 o;
    public Continuation w0;

    public zic(rj5 rj5Var, hu3 hu3Var) {
        super(bw4.a, q73.c);
        this.o = rj5Var;
        this.X = hu3Var;
        this.Y = ((Number) hu3Var.fold(0, new vg0(23))).intValue();
    }

    @Override // defpackage.rj5
    public final Object a(Object obj, Continuation continuation) {
        try {
            Object objR = r(continuation, obj);
            return objR == pu3.a ? objR : jue.a;
        } catch (Throwable th) {
            this.Z = new wl4(continuation.getContext(), th);
            throw th;
        }
    }

    @Override // defpackage.bh0, defpackage.qu3
    public final qu3 getCallerFrame() {
        Continuation continuation = this.w0;
        if (continuation instanceof qu3) {
            return (qu3) continuation;
        }
        return null;
    }

    @Override // defpackage.er3, kotlin.coroutines.Continuation
    public final hu3 getContext() {
        hu3 hu3Var = this.Z;
        return hu3Var == null ? bw4.a : hu3Var;
    }

    @Override // defpackage.bh0, defpackage.qu3
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Throwable thA = mcc.a(obj);
        if (thA != null) {
            this.Z = new wl4(getContext(), thA);
        }
        Continuation continuation = this.w0;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return pu3.a;
    }

    public final Object r(Continuation continuation, Object obj) {
        hu3 context = continuation.getContext();
        lp.m(context);
        hu3 hu3Var = this.Z;
        if (hu3Var != context) {
            if (hu3Var instanceof wl4) {
                throw new IllegalStateException(i0e.D("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((wl4) hu3Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new bk(13, this))).intValue() != this.Y) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.X + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.Z = context;
        }
        this.w0 = continuation;
        Object objInvoke = bjc.a.invoke(this.o, obj, this);
        if (!hhd.f(objInvoke, pu3.a)) {
            this.w0 = null;
        }
        return objInvoke;
    }
}

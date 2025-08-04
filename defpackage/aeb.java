package defpackage;

import java.io.Serializable;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class aeb extends er3 {
    public Object A0;
    public int B0;
    public /* synthetic */ Object C0;
    public final /* synthetic */ eeb D0;
    public int E0;
    public tf3 X;
    public i22 Y;
    public z6b Z;
    public eeb o;
    public b7b w0;
    public Object x0;
    public List y0;
    public Serializable z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aeb(eeb eebVar, Continuation continuation) {
        super(continuation);
        this.D0 = eebVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.C0 = obj;
        this.E0 |= Integer.MIN_VALUE;
        return this.D0.b(null, null, null, null, null, this);
    }
}

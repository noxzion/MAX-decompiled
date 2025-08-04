package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class oke extends l5e implements i26 {
    public int X;
    public final /* synthetic */ cle Y;
    public final /* synthetic */ ByteBuffer Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oke(cle cleVar, ByteBuffer byteBuffer, Continuation continuation) {
        super(2, continuation);
        this.Y = cleVar;
        this.Z = byteBuffer;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((oke) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new oke(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            AsynchronousByteChannel asynchronousByteChannel = this.Y.b;
            this.X = 1;
            zv1 zv1Var = new zv1(1, urd.y(this));
            zv1Var.n();
            asynchronousByteChannel.write(this.Z, zv1Var, ju.b);
            obj = zv1Var.m();
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}

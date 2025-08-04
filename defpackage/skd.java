package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class skd extends l5e implements i26 {
    public s16 X;
    public int Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ s16 w0;
    public final /* synthetic */ vkd x0;
    public final /* synthetic */ u16 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public skd(ArrayList arrayList, gc3 gc3Var, vkd vkdVar, okd okdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = arrayList;
        this.w0 = gc3Var;
        this.x0 = vkdVar;
        this.y0 = okdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((skd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new skd((ArrayList) this.Z, (gc3) this.w0, this.x0, (okd) this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        s16 s16Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            int i2 = 0;
            for (Object obj2 : this.Z) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    p23.G();
                    throw null;
                }
                xs7.E(this.x0.a, null, null, new rkd(i2, (okd) this.y0, (hx6) obj2, null), 3);
                i2 = i3;
            }
            s16 s16Var2 = this.w0;
            if (s16Var2 != null) {
                long size = r11.size() * 100;
                this.X = s16Var2;
                this.Y = 1;
                if (ek8.q(size, this) == pu3Var) {
                    return pu3Var;
                }
                s16Var = s16Var2;
            }
            return jue.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s16Var = this.X;
        wx3.H(obj);
        s16Var.invoke();
        return jue.a;
    }
}

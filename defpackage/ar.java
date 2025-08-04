package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ar extends l5e implements i26 {
    public int X;
    public final /* synthetic */ dr Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(dr drVar, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.Y = drVar;
        this.Z = z;
        this.w0 = z2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ar) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ar(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ni7 ni7Var = (ni7) this.Y.G0.getValue();
            Context contextT = this.Y.t();
            boolean z = this.Z;
            this.X = 1;
            obj = xs7.U(((n3a) ((pae) ni7Var.b.getValue())).b(), new mi7(z, ni7Var, contextT, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        Map map = (Map) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ju7.S(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            ud0 ud0Var = (ud0) entry.getKey();
            Drawable drawable = (Drawable) entry.getValue();
            Drawable drawableA = (Drawable) entry.getValue();
            if (drawableA instanceof rhe) {
                drawableA = ((rhe) drawableA).a(0.45f);
            }
            linkedHashMap.put(key, new g32(Boolean.FALSE, ud0Var, drawable, drawableA));
        }
        dr drVar = this.Y;
        k77[] k77VarArr = dr.N0;
        String strM = js.m(((j2b) drVar.u()).a, this.Z);
        ud0 ud0Var2 = strM != null ? new ud0(strM) : null;
        if (this.Z) {
            this.Y.A0 = linkedHashMap;
            this.Y.D0 = ud0Var2;
        } else {
            this.Y.B0 = linkedHashMap;
            this.Y.C0 = ud0Var2;
        }
        if (this.w0) {
            this.Y.z();
        }
        return jue.a;
    }
}

package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ov4 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ uv4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(uv4 uv4Var, Continuation continuation) {
        super(2, continuation);
        this.Z = uv4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ov4) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ov4 ov4Var = new ov4(this.Z, continuation);
        ov4Var.Y = obj;
        return ov4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rj5 rj5Var;
        Object objA;
        int i;
        int i2;
        int i3;
        Object[] objArr;
        ku4 ku4Var;
        pu3 pu3Var = pu3.a;
        int i4 = this.X;
        int i5 = 1;
        if (i4 == 0) {
            wx3.H(obj);
            rj5Var = (rj5) this.Y;
            c9 c9Var = this.Z.c;
            this.Y = rj5Var;
            this.X = 1;
            wv4 wv4Var = (wv4) c9Var.b;
            wv4Var.getClass();
            lg7 lg7VarC = hwf.c();
            int i6 = 0;
            while (i6 < 9) {
                Object[] objArr2 = fja.a[i6];
                int length = objArr2.length;
                int i7 = 0;
                while (i7 < length) {
                    Object obj2 = objArr2[i7];
                    if (obj2 instanceof String) {
                        i = i7;
                        i2 = length;
                        i3 = i6;
                        objArr = objArr2;
                        lg7VarC.add(new ku4(i6, i5, (CharSequence) obj2, null, wv4Var.c((String) obj2), 0L, 40));
                    } else {
                        i = i7;
                        i2 = length;
                        i3 = i6;
                        objArr = objArr2;
                        if (obj2 instanceof Object[]) {
                            Object[] objArr3 = (Object[]) obj2;
                            if (objArr3[0] instanceof Object[]) {
                                String str = ((String[][]) objArr3)[0][0];
                                Object[][] objArr4 = (Object[][]) objArr3;
                                int length2 = 0;
                                for (Object[] objArr5 : objArr4) {
                                    length2 += objArr5.length;
                                }
                                ArrayList arrayList = new ArrayList(length2);
                                for (Object[] objArr6 : objArr4) {
                                    u23.M(arrayList, objArr6);
                                }
                                ku4Var = new ku4(i3, i5, str, arrayList, wv4Var.c(str), 0L, 32);
                            } else {
                                String str2 = ((String[]) objArr3)[0];
                                ku4Var = new ku4(i3, i5, str2, cs.g0(objArr3), wv4Var.c(str2), 0L, 32);
                            }
                            lg7VarC.add(ku4Var);
                        }
                    }
                    i5++;
                    i7 = i + 1;
                    i6 = i3;
                    length = i2;
                    objArr2 = objArr;
                }
                i6++;
            }
            objA = hwf.a(lg7VarC);
            if (objA == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            rj5Var = (rj5) this.Y;
            wx3.H(obj);
            objA = obj;
        }
        this.Y = null;
        this.X = 2;
        if (rj5Var.a(objA, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}

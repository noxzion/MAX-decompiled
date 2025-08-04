package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jf4 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public int Y;
    public /* synthetic */ rj5 Z;
    public /* synthetic */ Object[] w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jf4(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        rj5 rj5Var = (rj5) obj;
        Object[] objArr = (Object[]) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                jf4 jf4Var = new jf4(3, continuation, 0);
                jf4Var.Z = rj5Var;
                jf4Var.w0 = objArr;
                return jf4Var.o(jue.a);
            case 1:
                jf4 jf4Var2 = new jf4(3, continuation, 1);
                jf4Var2.Z = rj5Var;
                jf4Var2.w0 = objArr;
                return jf4Var2.o(jue.a);
            case 2:
                jf4 jf4Var3 = new jf4(3, continuation, 2);
                jf4Var3.Z = rj5Var;
                jf4Var3.w0 = objArr;
                return jf4Var3.o(jue.a);
            case 3:
                jf4 jf4Var4 = new jf4(3, continuation, 3);
                jf4Var4.Z = rj5Var;
                jf4Var4.w0 = objArr;
                return jf4Var4.o(jue.a);
            default:
                jf4 jf4Var5 = new jf4(3, continuation, 4);
                jf4Var5.Z = rj5Var;
                jf4Var5.w0 = objArr;
                return jf4Var5.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                pu3 pu3Var = pu3.a;
                int i = this.Y;
                if (i == 0) {
                    wx3.H(obj);
                    rj5 rj5Var = this.Z;
                    List[] listArr = (List[]) this.w0;
                    ArrayList arrayList = new ArrayList();
                    for (List list : listArr) {
                        u23.K(list, arrayList);
                    }
                    this.Y = 1;
                    if (rj5Var.a(arrayList, this) == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            case 1:
                pu3 pu3Var2 = pu3.a;
                int i2 = this.Y;
                jue jueVar = jue.a;
                if (i2 == 0) {
                    wx3.H(obj);
                    rj5 rj5Var2 = this.Z;
                    this.Y = 1;
                    if (rj5Var2.a(jueVar, this) == pu3Var2) {
                        return pu3Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jueVar;
            case 2:
                pu3 pu3Var3 = pu3.a;
                int i3 = this.Y;
                if (i3 == 0) {
                    wx3.H(obj);
                    rj5 rj5Var3 = this.Z;
                    z4a[] z4aVarArr = (z4a[]) this.w0;
                    int iS = ju7.S(z4aVarArr.length);
                    if (iS < 16) {
                        iS = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
                    for (z4a z4aVar : z4aVarArr) {
                        linkedHashMap.put(z4aVar.a, z4aVar);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ju7.S(linkedHashMap.size()));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        linkedHashMap2.put(entry.getKey(), ((z4a) entry.getValue()).b);
                    }
                    bs5 bs5Var = new bs5(linkedHashMap2);
                    this.Y = 1;
                    if (rj5Var3.a(bs5Var, this) == pu3Var3) {
                        return pu3Var3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            case 3:
                pu3 pu3Var4 = pu3.a;
                int i4 = this.Y;
                if (i4 == 0) {
                    wx3.H(obj);
                    rj5 rj5Var4 = this.Z;
                    ArrayList arrayListX = cs.X((i22[]) this.w0);
                    int iS2 = ju7.S(q23.H(arrayListX, 10));
                    if (iS2 < 16) {
                        iS2 = 16;
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(iS2);
                    Iterator it = arrayListX.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        linkedHashMap3.put(new Long(((i22) next).a), next);
                    }
                    this.Y = 1;
                    if (rj5Var4.a(linkedHashMap3, this) == pu3Var4) {
                        return pu3Var4;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            default:
                pu3 pu3Var5 = pu3.a;
                int i5 = this.Y;
                if (i5 == 0) {
                    wx3.H(obj);
                    rj5 rj5Var5 = this.Z;
                    kta[] ktaVarArr = (kta[]) this.w0;
                    int iS3 = ju7.S(ktaVarArr.length);
                    if (iS3 < 16) {
                        iS3 = 16;
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(iS3);
                    for (kta ktaVar : ktaVarArr) {
                        linkedHashMap4.put(new Long(ktaVar.a), ktaVar);
                    }
                    this.Y = 1;
                    if (rj5Var5.a(linkedHashMap4, this) == pu3Var5) {
                        return pu3Var5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
        }
    }
}

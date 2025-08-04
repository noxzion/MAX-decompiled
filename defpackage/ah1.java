package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ah1 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ boolean Y;
    public /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah1(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ah1 ah1Var = new ah1(3, (Continuation) obj3, 0);
                ah1Var.Z = (vye) obj;
                ah1Var.Y = zBooleanValue;
                return ah1Var.o(jue.a);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ah1 ah1Var2 = new ah1(3, (Continuation) obj3, 1);
                ah1Var2.Y = zBooleanValue2;
                ah1Var2.Z = (we6) obj2;
                return ah1Var2.o(jue.a);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                ah1 ah1Var3 = new ah1(3, (Continuation) obj3, 2);
                ah1Var3.Z = (ne7) obj;
                ah1Var3.Y = zBooleanValue3;
                return ah1Var3.o(jue.a);
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                ah1 ah1Var4 = new ah1(3, (Continuation) obj3, 3);
                ah1Var4.Y = zBooleanValue4;
                ah1Var4.Z = (o46) obj2;
                return ah1Var4.o(jue.a);
            case 4:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                ah1 ah1Var5 = new ah1(3, (Continuation) obj3, 4);
                ah1Var5.Z = (List) obj;
                ah1Var5.Y = zBooleanValue5;
                return ah1Var5.o(jue.a);
            case 5:
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                ah1 ah1Var6 = new ah1(3, (Continuation) obj3, 5);
                ah1Var6.Z = (Map) obj;
                ah1Var6.Y = zBooleanValue6;
                return ah1Var6.o(jue.a);
            default:
                boolean zBooleanValue7 = ((Boolean) obj2).booleanValue();
                ah1 ah1Var7 = new ah1(3, (Continuation) obj3, 6);
                ah1Var7.Z = (oia) obj;
                ah1Var7.Y = zBooleanValue7;
                return ah1Var7.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                vye vyeVar = (vye) this.Z;
                if (!this.Y) {
                    return Boolean.FALSE;
                }
                int iOrdinal = vyeVar.ordinal();
                if (iOrdinal == 0) {
                    return Boolean.TRUE;
                }
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        return null;
                    }
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return Boolean.FALSE;
            case 1:
                wx3.H(obj);
                return this.Y ? (we6) this.Z : te6.c;
            case 2:
                wx3.H(obj);
                ne7 ne7Var = (ne7) this.Z;
                if (this.Y) {
                    return ne7Var;
                }
                return null;
            case 3:
                wx3.H(obj);
                return new wia(Boolean.valueOf(this.Y), (o46) this.Z);
            case 4:
                wx3.H(obj);
                return this.Y ? (List) this.Z : hw4.a;
            case 5:
                wx3.H(obj);
                return this.Y ? ((Map) this.Z).values() : hw4.a;
            default:
                wx3.H(obj);
                oia oiaVar = (oia) this.Z;
                boolean z = this.Y;
                int iOrdinal2 = oiaVar.ordinal();
                if (iOrdinal2 == 0) {
                    return nmf.a;
                }
                if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return new omf(z);
                }
                if (iOrdinal2 == 3) {
                    return mmf.a;
                }
                throw new NoWhenBranchMatchedException();
        }
    }
}

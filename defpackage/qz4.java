package defpackage;

import java.util.Arrays;
import kotlinx.serialization.SerializationException;

/* loaded from: classes.dex */
public final class qz4 implements l77 {
    public final Enum[] a;
    public final syc b;
    public final r7e c = new r7e(new gz3(6, this));

    public qz4(Enum[] enumArr, nz4 nz4Var) {
        this.a = enumArr;
        this.b = nz4Var;
    }

    @Override // defpackage.l77
    public final Object a(b9 b9Var) {
        int iQ = b9Var.q(d());
        Enum[] enumArr = this.a;
        if (iQ >= 0 && iQ < enumArr.length) {
            return enumArr[iQ];
        }
        throw new SerializationException(iQ + " is not among valid " + d().a() + " enum values, values size is " + enumArr.length);
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        Enum r5 = (Enum) obj;
        Enum[] enumArr = this.a;
        int iA0 = cs.a0(enumArr, r5);
        if (iA0 != -1) {
            ur3Var.g(d(), iA0);
            return;
        }
        throw new SerializationException(r5 + " is not a valid enum " + d().a() + ", must be one of " + Arrays.toString(enumArr));
    }

    @Override // defpackage.l77
    public final syc d() {
        return (syc) this.c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + d().a() + '>';
    }
}

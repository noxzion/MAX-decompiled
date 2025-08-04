package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class yo extends at7 {
    public final /* synthetic */ int B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo(int i) {
        super(17);
        this.B0 = i;
    }

    public static w05 Z(ija ijaVar) {
        String strP = ijaVar.p();
        strP.getClass();
        String strP2 = ijaVar.p();
        strP2.getClass();
        return new w05(strP, strP2, ijaVar.o(), ijaVar.o(), Arrays.copyOfRange(ijaVar.a, ijaVar.b, ijaVar.c));
    }

    @Override // defpackage.at7
    public final a39 m(f39 f39Var, ByteBuffer byteBuffer) {
        int i = 2;
        switch (this.B0) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                wx1 wx1Var = new wx1(byteBuffer.array(), byteBuffer.limit(), 2, (byte) 0);
                int i2 = 12;
                wx1Var.t(12);
                int iF = (wx1Var.f() + wx1Var.i(12)) - 4;
                wx1Var.t(44);
                wx1Var.u(wx1Var.i(12));
                wx1Var.t(16);
                ArrayList arrayList = new ArrayList();
                while (wx1Var.f() < iF) {
                    wx1Var.t(48);
                    int i3 = wx1Var.i(8);
                    wx1Var.t(4);
                    int iF2 = wx1Var.f() + wx1Var.i(i2);
                    String str = null;
                    String str2 = null;
                    while (wx1Var.f() < iF2) {
                        int i4 = wx1Var.i(8);
                        int i5 = wx1Var.i(8);
                        int iF3 = wx1Var.f() + i5;
                        if (i4 == i) {
                            int i6 = wx1Var.i(16);
                            wx1Var.t(8);
                            if (i6 == 3) {
                                while (wx1Var.f() < iF3) {
                                    int i7 = wx1Var.i(8);
                                    Charset charset = f22.a;
                                    byte[] bArr = new byte[i7];
                                    wx1Var.l(i7, bArr);
                                    String str3 = new String(bArr, charset);
                                    int i8 = wx1Var.i(8);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        wx1Var.u(wx1Var.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i4 == 21) {
                            Charset charset2 = f22.a;
                            byte[] bArr2 = new byte[i5];
                            wx1Var.l(i5, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        wx1Var.q(iF3 * 8);
                        i = 2;
                    }
                    wx1Var.q(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new wo(i3, str.concat(str2)));
                    }
                    i = 2;
                    i2 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new a39(arrayList);
            default:
                return new a39(Z(new ija(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}

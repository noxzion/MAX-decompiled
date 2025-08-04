package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class xo extends xs7 {
    public final /* synthetic */ int E;

    public /* synthetic */ xo(int i) {
        this.E = i;
    }

    public static v05 V(yze yzeVar) {
        String strQ = yzeVar.q();
        strQ.getClass();
        String strQ2 = yzeVar.q();
        strQ2.getClass();
        return new v05(strQ, strQ2, yzeVar.p(), yzeVar.p(), Arrays.copyOfRange(yzeVar.a, yzeVar.b, yzeVar.c));
    }

    @Override // defpackage.xs7
    public final y29 k(e39 e39Var, ByteBuffer byteBuffer) {
        switch (this.E) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                wx1 wx1Var = new wx1(byteBuffer.array(), byteBuffer.limit(), 1, (byte) 0);
                int i = 12;
                wx1Var.t(12);
                int iF = (wx1Var.f() + wx1Var.i(12)) - 4;
                wx1Var.t(44);
                wx1Var.u(wx1Var.i(12));
                wx1Var.t(16);
                ArrayList arrayList = new ArrayList();
                while (wx1Var.f() < iF) {
                    wx1Var.t(48);
                    int i2 = wx1Var.i(8);
                    wx1Var.t(4);
                    int iF2 = wx1Var.f() + wx1Var.i(i);
                    String str = null;
                    String str2 = null;
                    while (wx1Var.f() < iF2) {
                        int i3 = wx1Var.i(8);
                        int i4 = wx1Var.i(8);
                        int iF3 = wx1Var.f() + i4;
                        if (i3 == 2) {
                            int i5 = wx1Var.i(16);
                            wx1Var.t(8);
                            if (i5 == 3) {
                                while (wx1Var.f() < iF3) {
                                    int i6 = wx1Var.i(8);
                                    Charset charset = f22.a;
                                    byte[] bArr = new byte[i6];
                                    wx1Var.l(i6, bArr);
                                    String str3 = new String(bArr, charset);
                                    int i7 = wx1Var.i(8);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        wx1Var.u(wx1Var.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i3 == 21) {
                            Charset charset2 = f22.a;
                            byte[] bArr2 = new byte[i4];
                            wx1Var.l(i4, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        wx1Var.q(iF3 * 8);
                    }
                    wx1Var.q(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new vo(i2, str2.length() != 0 ? str.concat(str2) : new String(str)));
                    }
                    i = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new y29(arrayList);
            default:
                return new y29(V(new yze(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}

package defpackage;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class qd3 {
    public int a;
    public boolean b;
    public boolean c;
    public final List d;

    public qd3(List list) {
        this.d = list;
    }

    public final pd3 a(SSLSocket sSLSocket) throws UnknownServiceException, CloneNotSupportedException {
        pd3 pd3Var;
        int i;
        boolean z;
        int i2 = this.a;
        List list = this.d;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                pd3Var = null;
                break;
            }
            pd3Var = (pd3) list.get(i2);
            if (pd3Var.b(sSLSocket)) {
                this.a = i2 + 1;
                break;
            }
            i2++;
        }
        if (pd3Var == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.c + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        int i3 = this.a;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((pd3) list.get(i3)).b(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.b = z;
        boolean z2 = this.c;
        String[] strArr = pd3Var.c;
        String[] strArrO = strArr != null ? nze.o(sSLSocket.getEnabledCipherSuites(), strArr, ky2.b) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = pd3Var.d;
        String[] strArrO2 = strArr2 != null ? nze.o(sSLSocket.getEnabledProtocols(), strArr2, ng9.b) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        zo4 zo4Var = ky2.b;
        byte[] bArr = nze.a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (zo4Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            String str = supportedCipherSuites[i];
            strArrO = (String[]) Arrays.copyOf(strArrO, strArrO.length + 1);
            strArrO[strArrO.length - 1] = str;
        }
        od3 od3Var = new od3(pd3Var);
        od3Var.c((String[]) Arrays.copyOf(strArrO, strArrO.length));
        od3Var.f((String[]) Arrays.copyOf(strArrO2, strArrO2.length));
        pd3 pd3VarA = od3Var.a();
        if (pd3VarA.c() != null) {
            sSLSocket.setEnabledProtocols(pd3VarA.d);
        }
        if (pd3VarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(pd3VarA.c);
        }
        return pd3Var;
    }
}

package defpackage;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import java.net.URLDecoder;

/* loaded from: classes.dex */
public final class lz3 extends fh0 {
    public yz3 X;
    public byte[] Y;
    public int Z;
    public int w0;

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) throws ParserException, DataSourceException {
        d();
        this.X = yz3Var;
        Uri uriNormalizeScheme = yz3Var.a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        oyb.c("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i = oze.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new ParserException("Unexpected URI format: " + uriNormalizeScheme, null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.Y = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw new ParserException(rf0.h("Error while parsing Base64 encoded string: ", str), e, true, 0);
            }
        } else {
            this.Y = URLDecoder.decode(str, f22.a.name()).getBytes(f22.c);
        }
        byte[] bArr = this.Y;
        long length = bArr.length;
        long j = yz3Var.f;
        if (j > length) {
            this.Y = null;
            throw new DataSourceException(2008);
        }
        int i2 = (int) j;
        this.Z = i2;
        int length2 = bArr.length - i2;
        this.w0 = length2;
        long j2 = yz3Var.g;
        if (j2 != -1) {
            this.w0 = (int) Math.min(length2, j2);
        }
        e(yz3Var);
        return j2 != -1 ? j2 : this.w0;
    }

    @Override // defpackage.qz3
    public final void close() {
        if (this.Y != null) {
            this.Y = null;
            c();
        }
        this.X = null;
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        yz3 yz3Var = this.X;
        if (yz3Var != null) {
            return yz3Var.a;
        }
        return null;
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.w0;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.Y;
        int i4 = oze.a;
        System.arraycopy(bArr2, this.Z, bArr, i, iMin);
        this.Z += iMin;
        this.w0 -= iMin;
        b(iMin);
        return iMin;
    }
}

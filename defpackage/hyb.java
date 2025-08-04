package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public final class hyb extends eh0 {
    public final Resources X;
    public final String Y;
    public Uri Z;
    public AssetFileDescriptor w0;
    public FileInputStream x0;
    public long y0;
    public boolean z0;

    public hyb(Context context) {
        super(false);
        this.X = context.getResources();
        this.Y = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.oz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long N(defpackage.xz3 r20) throws com.google.android.exoplayer2.upstream.DataSourceException, android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyb.N(xz3):long");
    }

    @Override // defpackage.oz3
    public final void close() {
        this.Z = null;
        try {
            try {
                FileInputStream fileInputStream = this.x0;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.x0 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.w0;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new RawResourceDataSource$RawResourceDataSourceException(null, e, 2000);
                    }
                } finally {
                    this.w0 = null;
                    if (this.z0) {
                        this.z0 = false;
                        c();
                    }
                }
            } catch (Throwable th) {
                this.x0 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.w0;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.w0 = null;
                        if (this.z0) {
                            this.z0 = false;
                            c();
                        }
                        throw th;
                    } finally {
                        this.w0 = null;
                        if (this.z0) {
                            this.z0 = false;
                            c();
                        }
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, e2, 2000);
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSource$RawResourceDataSourceException(null, e3, 2000);
        }
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        return this.Z;
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.y0;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new RawResourceDataSource$RawResourceDataSourceException(null, e, 2000);
            }
        }
        FileInputStream fileInputStream = this.x0;
        int i3 = mze.a;
        int i4 = fileInputStream.read(bArr, i, i2);
        if (i4 == -1) {
            if (this.y0 == -1) {
                return -1;
            }
            throw new RawResourceDataSource$RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j2 = this.y0;
        if (j2 != -1) {
            this.y0 = j2 - i4;
        }
        b(i4);
        return i4;
    }
}

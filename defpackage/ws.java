package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class ws extends eh0 {
    public final AssetManager X;
    public Uri Y;
    public InputStream Z;
    public long w0;
    public boolean x0;

    public ws(Context context) {
        super(false);
        this.X = context.getAssets();
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) throws IOException {
        try {
            Uri uri = xz3Var.a;
            long j = xz3Var.f;
            this.Y = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            d();
            InputStream inputStreamOpen = this.X.open(path, 1);
            this.Z = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new AssetDataSource$AssetDataSourceException(null, 2008);
            }
            long j2 = xz3Var.g;
            if (j2 != -1) {
                this.w0 = j2;
            } else {
                long jAvailable = this.Z.available();
                this.w0 = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.w0 = -1L;
                }
            }
            this.x0 = true;
            e(xz3Var);
            return this.w0;
        } catch (AssetDataSource$AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSource$AssetDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // defpackage.oz3
    public final void close() {
        this.Y = null;
        try {
            try {
                InputStream inputStream = this.Z;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new AssetDataSource$AssetDataSourceException(e, 2000);
            }
        } finally {
            this.Z = null;
            if (this.x0) {
                this.x0 = false;
                c();
            }
        }
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        return this.Y;
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.w0;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new AssetDataSource$AssetDataSourceException(e, 2000);
            }
        }
        InputStream inputStream = this.Z;
        int i3 = mze.a;
        int i4 = inputStream.read(bArr, i, i2);
        if (i4 == -1) {
            return -1;
        }
        long j2 = this.w0;
        if (j2 != -1) {
            this.w0 = j2 - i4;
        }
        b(i4);
        return i4;
    }
}

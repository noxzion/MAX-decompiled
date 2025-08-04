package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.datasource.ContentDataSource$ContentDataSourceException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class rp3 extends fh0 {
    public final ContentResolver X;
    public Uri Y;
    public AssetFileDescriptor Z;
    public FileInputStream w0;
    public long x0;
    public boolean y0;

    public rp3(Context context) {
        super(false);
        this.X = context.getContentResolver();
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = yz3Var.a.normalizeScheme();
            this.Y = uriNormalizeScheme;
            d();
            boolean zEquals = "content".equals(uriNormalizeScheme.getScheme());
            ContentResolver contentResolver = this.X;
            if (zEquals) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.Z = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSource$ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.w0 = fileInputStream;
            long j = yz3Var.f;
            if (length != -1 && j > length) {
                throw new ContentDataSource$ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(startOffset + j) - startOffset;
            if (jSkip != j) {
                throw new ContentDataSource$ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.x0 = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.x0 = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSource$ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j2 = length - jSkip;
                this.x0 = j2;
                if (j2 < 0) {
                    throw new ContentDataSource$ContentDataSourceException(null, 2008);
                }
            }
            long j3 = yz3Var.g;
            if (j3 != -1) {
                long j4 = this.x0;
                this.x0 = j4 == -1 ? j3 : Math.min(j4, j3);
            }
            this.y0 = true;
            e(yz3Var);
            return j3 != -1 ? j3 : this.x0;
        } catch (ContentDataSource$ContentDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new ContentDataSource$ContentDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // defpackage.qz3
    public final void close() {
        this.Y = null;
        try {
            try {
                FileInputStream fileInputStream = this.w0;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.w0 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.Z;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new ContentDataSource$ContentDataSourceException(e, 2000);
                    }
                } finally {
                    this.Z = null;
                    if (this.y0) {
                        this.y0 = false;
                        c();
                    }
                }
            } catch (Throwable th) {
                this.w0 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.Z;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.Z = null;
                        if (this.y0) {
                            this.y0 = false;
                            c();
                        }
                        throw th;
                    } finally {
                        this.Z = null;
                        if (this.y0) {
                            this.y0 = false;
                            c();
                        }
                    }
                } catch (IOException e2) {
                    throw new ContentDataSource$ContentDataSourceException(e2, 2000);
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSource$ContentDataSourceException(e3, 2000);
        }
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        return this.Y;
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.x0;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new ContentDataSource$ContentDataSourceException(e, 2000);
            }
        }
        FileInputStream fileInputStream = this.w0;
        int i3 = oze.a;
        int i4 = fileInputStream.read(bArr, i, i2);
        if (i4 == -1) {
            return -1;
        }
        long j2 = this.x0;
        if (j2 != -1) {
            this.x0 = j2 - i4;
        }
        b(i4);
        return i4;
    }
}

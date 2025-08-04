package defpackage;

import java.util.Locale;

/* loaded from: classes.dex */
public final class l24 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public int m;

    public /* synthetic */ l24(int i) {
        this.a = i;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                int i = this.b;
                int i2 = this.c;
                int i3 = this.d;
                int i4 = this.e;
                int i5 = this.f;
                int i6 = this.g;
                int i7 = this.h;
                int i8 = this.i;
                int i9 = this.j;
                int i10 = this.k;
                long j = this.l;
                int i11 = this.m;
                int i12 = mze.a;
                Locale locale = Locale.US;
                StringBuilder sbI = rf0.i("DecoderCounters {\n decoderInits=", i, ",\n decoderReleases=", i2, "\n queuedInputBuffers=");
                th2.l(sbI, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
                th2.l(sbI, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
                th2.l(sbI, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
                th2.l(sbI, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
                sbI.append(j);
                sbI.append("\n videoFrameProcessingOffsetCount=");
                sbI.append(i11);
                sbI.append("\n}");
                return sbI.toString();
            default:
                int i13 = this.b;
                int i14 = this.c;
                int i15 = this.d;
                int i16 = this.e;
                int i17 = this.f;
                int i18 = this.g;
                int i19 = this.h;
                int i20 = this.i;
                int i21 = this.j;
                int i22 = this.k;
                long j2 = this.l;
                int i23 = this.m;
                int i24 = oze.a;
                Locale locale2 = Locale.US;
                StringBuilder sbI2 = rf0.i("DecoderCounters {\n decoderInits=", i13, ",\n decoderReleases=", i14, "\n queuedInputBuffers=");
                th2.l(sbI2, i15, "\n skippedInputBuffers=", i16, "\n renderedOutputBuffers=");
                th2.l(sbI2, i17, "\n skippedOutputBuffers=", i18, "\n droppedBuffers=");
                th2.l(sbI2, i19, "\n droppedInputBuffers=", i20, "\n maxConsecutiveDroppedBuffers=");
                th2.l(sbI2, i21, "\n droppedToKeyframeEvents=", i22, "\n totalVideoFrameProcessingOffsetUs=");
                sbI2.append(j2);
                sbI2.append("\n videoFrameProcessingOffsetCount=");
                sbI2.append(i23);
                sbI2.append("\n}");
                return sbI2.toString();
        }
    }
}

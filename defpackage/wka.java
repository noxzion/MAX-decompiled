package defpackage;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import org.webrtc.EglBase;
import org.webrtc.HardwareVideoEncoderFactory;
import org.webrtc.SoftwareVideoEncoderFactory;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoEncoderFactory;

/* loaded from: classes2.dex */
public final class wka implements VideoEncoderFactory, iy7 {
    public VideoCodecInfo X;
    public final HardwareVideoEncoderFactory a;
    public final yka c;
    public final xwb o;
    public final SoftwareVideoEncoderFactory b = new SoftwareVideoEncoderFactory();
    public final CopyOnWriteArraySet Y = new CopyOnWriteArraySet();

    public wka(EglBase.Context context, boolean z, xwb xwbVar) {
        this.a = new HardwareVideoEncoderFactory(context, false, false);
        this.c = z ? new yka(this, xwbVar) : null;
        this.o = xwbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    @Override // org.webrtc.VideoEncoderFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.webrtc.VideoEncoder createEncoder(org.webrtc.VideoCodecInfo r7) {
        /*
            r6 = this;
            yka r0 = r6.c
            if (r0 == 0) goto L2d
            java.lang.String r1 = r7.name
            java.lang.String r2 = "VP9"
            boolean r1 = defpackage.hhd.f(r1, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "isSoftwareCodecProhibited check for: "
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r3 = ", resulted as "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "PatchedVideoEncoderFactoryCodecSelector"
            xwb r0 = r0.b
            r0.log(r3, r2)
            if (r1 == 0) goto L2d
            r0 = 1
            goto L2e
        L2d:
            r0 = 0
        L2e:
            org.webrtc.HardwareVideoEncoderFactory r1 = r6.a
            org.webrtc.VideoEncoder r1 = r1.createEncoder(r7)
            if (r1 == 0) goto L3b
            if (r0 != 0) goto L39
            goto L3b
        L39:
            r0 = 0
            goto L41
        L3b:
            org.webrtc.SoftwareVideoEncoderFactory r0 = r6.b
            org.webrtc.VideoEncoder r0 = r0.createEncoder(r7)
        L41:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Encoder is about to create: "
            r2.<init>(r3)
            java.lang.String r3 = r7.name
            r2.append(r3)
            java.lang.String r3 = " hw="
            r2.append(r3)
            java.lang.String r3 = "true"
            java.lang.String r4 = "false"
            if (r1 != 0) goto L5a
            r5 = r4
            goto L5b
        L5a:
            r5 = r3
        L5b:
            r2.append(r5)
            java.lang.String r5 = " sw="
            r2.append(r5)
            if (r0 != 0) goto L66
            r3 = r4
        L66:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            xwb r3 = r6.o
            java.lang.String r4 = "PatchedVideoEncoderFactory"
            r3.log(r4, r2)
            r6.X = r7
            java.util.concurrent.CopyOnWriteArraySet r6 = r6.Y
            java.util.Iterator r6 = r6.iterator()
        L7c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L9f
            java.lang.Object r7 = r6.next()
            myf r7 = (defpackage.myf) r7
            zla r7 = (defpackage.zla) r7
            r7.getClass()
            rla r2 = new rla
            r3 = 0
            r2.<init>(r7, r3)
            tyf r3 = new tyf
            r4 = 1
            r3.<init>(r7, r2, r4)
            java.lang.String r2 = "onNewCodecIsCreating"
            r7.i(r2, r3)
            goto L7c
        L9f:
            if (r1 == 0) goto La9
            if (r0 == 0) goto La9
            org.webrtc.VideoEncoderFallback r6 = new org.webrtc.VideoEncoderFallback
            r6.<init>(r0, r1)
            return r6
        La9:
            if (r1 == 0) goto Lac
            goto Lad
        Lac:
            r1 = r0
        Lad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wka.createEncoder(org.webrtc.VideoCodecInfo):org.webrtc.VideoEncoder");
    }

    @Override // org.webrtc.VideoEncoderFactory
    public final VideoEncoderFactory.VideoEncoderSelector getEncoderSelector() {
        return this.c;
    }

    @Override // org.webrtc.VideoEncoderFactory
    public final VideoCodecInfo[] getSupportedCodecs() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(Arrays.asList(this.a.getSupportedCodecs()));
        linkedHashSet.addAll(Arrays.asList(this.b.getSupportedCodecs()));
        return (VideoCodecInfo[]) linkedHashSet.toArray(new VideoCodecInfo[linkedHashSet.size()]);
    }

    @Override // defpackage.iy7
    public final void q(jy7 jy7Var) {
        yka ykaVar = this.c;
        if (ykaVar != null) {
            ykaVar.q(jy7Var);
        }
    }
}

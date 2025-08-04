package defpackage;

import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.Size;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* loaded from: classes2.dex */
public final class z7f extends cf3 implements SurfaceTextureHelper.FrameGeometryAdjuster {
    public volatile float A0;
    public final PeerConnectionFactory Y;
    public final lyf Z;
    public SurfaceTextureHelper w0;
    public j1c x0;
    public final y4f y0;
    public volatile Size z0;

    public z7f(PeerConnectionFactory peerConnectionFactory, String str, MediaStream mediaStream, Integer num, boolean z, lyf lyfVar, xwb xwbVar) {
        super(str, mediaStream, xwbVar);
        this.Y = peerConnectionFactory;
        this.Z = lyfVar;
        this.y0 = new y4f(z, num != null ? num.intValue() : 960, new h87(1, this, z7f.class, "logBufferTransform", "logBufferTransform(Ljava/lang/String;)V", 0, 21));
        this.z0 = new Size(960, 540);
        this.A0 = 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    @Override // org.webrtc.SurfaceTextureHelper.FrameGeometryAdjuster
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.webrtc.SurfaceTextureHelper.FrameGeometry adjustFrameGeometry(android.graphics.Matrix r7, int r8, int r9) {
        /*
            r6 = this;
            y4f r6 = r6.y0
            r6.getClass()
            java.lang.String r0 = "x"
            if (r8 == 0) goto L8e
            if (r9 != 0) goto Ld
            goto L8e
        Ld:
            zna r1 = r6.f
            java.lang.Integer r2 = r6.d
            java.lang.Integer r3 = r6.e
            int r4 = r6.c
            if (r2 == 0) goto L26
            if (r3 == 0) goto L26
            int r2 = r2.intValue()
            int r3 = r3.intValue()
            int r4 = java.lang.Math.min(r2, r3)
            goto L33
        L26:
            if (r2 == 0) goto L2d
            int r4 = r2.intValue()
            goto L33
        L2d:
            if (r3 == 0) goto L33
            int r4 = r3.intValue()
        L33:
            if (r1 == 0) goto L57
            java.lang.Integer r2 = r6.g
            if (r2 != 0) goto L3a
            goto L57
        L3a:
            int r2 = r2.intValue()
            if (r2 != r8) goto L57
            java.lang.Integer r2 = r6.h
            if (r2 != 0) goto L45
            goto L57
        L45:
            int r2 = r2.intValue()
            if (r2 != r9) goto L57
            java.lang.Integer r2 = r6.i
            if (r2 != 0) goto L50
            goto L57
        L50:
            int r2 = r2.intValue()
            if (r2 != r4) goto L57
            goto La9
        L57:
            zna r1 = r6.a(r8, r9)
            r6.f = r1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r6.g = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            r6.h = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r6.i = r2
            u16 r6 = r6.b
            int r2 = r1.g
            int r3 = r1.h
            java.lang.String r4 = "get new transform "
            java.lang.String r5 = " -> "
            java.lang.StringBuilder r4 = defpackage.rf0.i(r4, r8, r0, r9, r5)
            r4.append(r2)
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            r6.invoke(r0)
            goto La9
        L8e:
            u16 r6 = r6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Wrong frame size: "
            r1.<init>(r2)
            r1.append(r8)
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = r1.toString()
            r6.invoke(r0)
            w4f r1 = defpackage.w4f.a
        La9:
            org.webrtc.SurfaceTextureHelper$FrameGeometry r6 = r1.a(r7, r8, r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7f.adjustFrameGeometry(android.graphics.Matrix, int, int):org.webrtc.SurfaceTextureHelper$FrameGeometry");
    }

    @Override // defpackage.cf3
    public final void b(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack) {
        VideoTrack videoTrack = (VideoTrack) mediaStreamTrack;
        videoTrack.setContentHint(VideoTrack.ContentHint.NONE);
        if (mediaStream != null) {
            mediaStream.addTrack(videoTrack);
        }
    }

    @Override // defpackage.cf3
    public final void c(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack) {
        VideoTrack videoTrack = (VideoTrack) mediaStreamTrack;
        if (mediaStream != null) {
            mediaStream.removeTrack(videoTrack);
        }
        SurfaceTextureHelper surfaceTextureHelper = this.w0;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
        }
        this.w0 = null;
    }

    @Override // defpackage.cf3
    public final MediaSource g() {
        return this.Y.createVideoSource(false);
    }

    @Override // defpackage.cf3
    public final MediaStreamTrack h(String str, MediaSource mediaSource) {
        return this.Y.createVideoTrack(str, (VideoSource) mediaSource);
    }

    @Override // defpackage.cf3
    public final String j() {
        return "VideoRecord";
    }

    @Override // defpackage.cf3
    public final void m() {
        super.m();
        this.x0 = null;
    }

    public final String toString() {
        return "OkSdkVideoRecord(isScreenCast=false)";
    }

    public final void u() {
        VideoSource videoSource = (VideoSource) ((MediaSource) this.o);
        if (videoSource == null) {
            ((xwb) this.c).log("VideoRecord", "No source while trying to update video format");
            return;
        }
        Size sizeB = this.y0.b(this.z0.width, this.z0.height);
        if (sizeB == null) {
            sizeB = new Size(960, 540);
        }
        ((xwb) this.c).log("VideoRecord", me4.g("Apply output format adaptation: size= ", sizeB.width, sizeB.height, "x"));
        videoSource.adaptOutputFormat(sizeB.width, sizeB.height, a24.X(this.A0 * 24.0f));
    }
}

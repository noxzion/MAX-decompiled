package defpackage;

import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* loaded from: classes2.dex */
public final class goc extends cf3 {
    public final PeerConnectionFactory Y;
    public SurfaceTextureHelper Z;
    public final w4g w0;

    public goc(PeerConnectionFactory peerConnectionFactory, String str, MediaStream mediaStream, xwb xwbVar, ygd ygdVar, ufc ufcVar) {
        super(str, mediaStream, xwbVar);
        this.Y = peerConnectionFactory;
        this.w0 = new w4g(ufcVar, ygdVar);
    }

    @Override // defpackage.cf3
    public final void b(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack) {
        VideoTrack videoTrack = (VideoTrack) mediaStreamTrack;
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
        SurfaceTextureHelper surfaceTextureHelper = this.Z;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
        }
        this.Z = null;
    }

    @Override // defpackage.cf3
    public final MediaSource g() {
        return this.Y.createVideoSource(false);
    }

    @Override // defpackage.cf3
    public final MediaStreamTrack h(String str, MediaSource mediaSource) {
        return this.Y.createVideoTrack(str, (VideoSource) mediaSource);
    }

    public final String toString() {
        return "OkSdkScreenShareRecord";
    }

    public final void u(int i, int i2, int i3) {
        n3f n3fVar;
        int iX;
        if (i <= 0 || i2 <= 0 || i < i2 || i3 <= 0) {
            n3fVar = null;
        } else {
            int i4 = 320;
            if (i < 320) {
                iX = a24.X(320 * (i2 / i)) / 16;
            } else {
                i4 = (i / 16) * 16;
                iX = i2 / 16;
            }
            int i5 = iX * 16;
            int i6 = i4;
            n3fVar = new n3f(i6, i5, i5, i6, i3);
        }
        if (n3fVar == null) {
            return;
        }
        VideoSource videoSource = (VideoSource) ((MediaSource) this.o);
        if (videoSource != null) {
            videoSource.adaptOutputFormat(n3fVar.a, n3fVar.b, n3fVar.c, n3fVar.d, i3);
        }
        String strJ = j();
        StringBuilder sb = new StringBuilder("Set screenshare dimensions to ");
        sb.append(n3fVar.a);
        sb.append(" x ");
        th2.l(sb, n3fVar.b, " by requested ", i, " x ");
        sb.append(i2);
        sb.append(" fps ");
        sb.append(i3);
        ((xwb) this.c).log(strJ, sb.toString());
    }
}

package defpackage;

import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;

/* loaded from: classes2.dex */
public final class l50 extends cf3 {
    public final PeerConnectionFactory Y;

    public l50(PeerConnectionFactory peerConnectionFactory, String str, MediaStream mediaStream, xwb xwbVar) {
        super(str, mediaStream, xwbVar);
        this.Y = peerConnectionFactory;
    }

    @Override // defpackage.cf3
    public final void b(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack) {
        AudioTrack audioTrack = (AudioTrack) mediaStreamTrack;
        if (mediaStream != null) {
            mediaStream.addTrack(audioTrack);
        }
    }

    @Override // defpackage.cf3
    public final void c(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack) {
        AudioTrack audioTrack = (AudioTrack) mediaStreamTrack;
        if (mediaStream != null) {
            mediaStream.removeTrack(audioTrack);
        }
    }

    @Override // defpackage.cf3
    public final MediaSource g() {
        return this.Y.createAudioSource(new MediaConstraints());
    }

    @Override // defpackage.cf3
    public final MediaStreamTrack h(String str, MediaSource mediaSource) {
        return this.Y.createAudioTrack(str, (AudioSource) mediaSource);
    }

    public final String toString() {
        return "OkSdkAudioRecord";
    }
}

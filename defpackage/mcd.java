package defpackage;

import org.webrtc.PeerConnectionFactory;
import org.webrtc.audio.JavaAudioDeviceModule;

/* loaded from: classes2.dex */
public final /* synthetic */ class mcd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ocd b;

    public /* synthetic */ mcd(ocd ocdVar, int i) {
        this.a = i;
        this.b = ocdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                JavaAudioDeviceModule javaAudioDeviceModule = this.b.g;
                if (javaAudioDeviceModule != null) {
                    javaAudioDeviceModule.restartAudioRecording();
                    break;
                }
                break;
            default:
                ocd ocdVar = this.b;
                ocdVar.b.log("SharedPeerConnectionFac", "releaseInternal");
                PeerConnectionFactory peerConnectionFactory = ocdVar.d;
                if (peerConnectionFactory != null) {
                    mh9 mh9Var = ocdVar.i;
                    if (mh9Var != null) {
                        mh9Var.a(ocdVar.j);
                    }
                    peerConnectionFactory.dispose();
                    ocdVar.b.log("SharedPeerConnectionFac", d59.c(peerConnectionFactory) + " was disposed.");
                    ocdVar.d = null;
                }
                JavaAudioDeviceModule javaAudioDeviceModule2 = ocdVar.g;
                if (javaAudioDeviceModule2 != null) {
                    javaAudioDeviceModule2.release();
                    ocdVar.g = null;
                    break;
                }
                break;
        }
    }
}

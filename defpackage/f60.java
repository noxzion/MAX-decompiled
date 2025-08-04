package defpackage;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class f60 extends AudioManager.AudioRecordingCallback {
    public final /* synthetic */ g60 a;

    public f60(g60 g60Var) {
        this.a = g60Var;
    }

    @Override // android.media.AudioManager.AudioRecordingCallback
    public final void onRecordingConfigChanged(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) it.next();
            int clientAudioSessionId = audioRecordingConfiguration.getClientAudioSessionId();
            g60 g60Var = this.a;
            if (clientAudioSessionId == g60Var.a.getAudioSessionId()) {
                g60Var.d(audioRecordingConfiguration.isClientSilenced());
                return;
            }
        }
    }
}

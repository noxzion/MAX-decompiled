package defpackage;

import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.dev.MediaDumpManager;
import ru.ok.android.externcalls.sdk.dev.internal.MediaDumpManagerImpl;

/* loaded from: classes2.dex */
public final /* synthetic */ class ax0 implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ax0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        switch (this.a) {
            case 0:
                ((Runnable) this.b).run();
                break;
            case 1:
                xwb xwbVar = (xwb) ((k40) this.b).X;
                if (jSONObject != null && "command-discarded".equals(jSONObject.optString("error"))) {
                    xwbVar.log("MediaSettingsSender", "change-media-settings command was merged with ongoing one");
                    break;
                } else {
                    xwbVar.log("MediaSettingsSender", "change-media-settings error" + jSONObject);
                    break;
                }
                break;
            default:
                MediaDumpManagerImpl.requestMediaDump$lambda$0((MediaDumpManager.RemoteMediaDumpRequestListener) this.b, jSONObject);
                break;
        }
    }
}

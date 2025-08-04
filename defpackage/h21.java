package defpackage;

import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.factory.CreateConfParams;
import ru.ok.android.externcalls.sdk.factory.JoinByLinkParams;

/* loaded from: classes.dex */
public final /* synthetic */ class h21 implements u16 {
    public final /* synthetic */ u16 X;
    public final /* synthetic */ u16 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ gpd c;
    public final /* synthetic */ l21 o;

    public /* synthetic */ h21(Object obj, long j, gpd gpdVar, l21 l21Var, to1 to1Var, f fVar, int i) {
        this.a = i;
        this.Z = obj;
        this.b = j;
        this.c = gpdVar;
        this.o = l21Var;
        this.X = to1Var;
        this.Y = fVar;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return ((CreateConfParams.Builder) obj).setPayload(((JSONObject) this.Z).toString()).setMyId(xja.c(this.b)).setStartWithVideo(this.c.b).setEventListener((ConversationEventsListener) this.o.b.getValue()).setOnPrepared(this.X).setOnError(this.Y).build();
            default:
                return ((JoinByLinkParams.Builder) obj).setLink((String) this.Z).setMyId(xja.c(this.b)).setStartWithVideo(this.c.b).setEventListener((ConversationEventsListener) this.o.b.getValue()).setOnPrepared(this.X).setOnError(this.Y).build();
        }
    }
}

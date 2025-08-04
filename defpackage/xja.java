package defpackage;

import java.util.List;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.layout.ConversationVideoTrackParticipantKey;

/* loaded from: classes.dex */
public abstract class xja {
    public static final me1 a() {
        le1 le1Var = le1.c;
        ParticipantId participantIdD = d(le1Var);
        k88 k88Var = k88.a;
        return new me1(le1Var, k88Var, k88Var, k88Var, false, false, new t8f(false, new ConversationVideoTrackParticipantKey.Builder().setParticipantId(participantIdD).build(), false), new t8f(false, new ConversationVideoTrackParticipantKey.Builder().setParticipantId(participantIdD).setType(w8f.b).build(), false), false, false, false, false, false, 0L, true, false, false, false, false, false, hw4.a, 1);
    }

    public static final le1 b(ParticipantId participantId) {
        Integer numG;
        int iIntValue = 0;
        List listQ0 = h0e.q0(participantId.id, new String[]{":"}, false, 6);
        if (listQ0.size() > 1 && (numG = o0e.G((String) listQ0.get(1))) != null) {
            iIntValue = numG.intValue();
        }
        return new le1(Long.parseLong((String) o23.V(listQ0)), iIntValue);
    }

    public static final ParticipantId c(long j) {
        return ParticipantId.authorized(String.valueOf(j));
    }

    public static final ParticipantId d(le1 le1Var) {
        return new ParticipantId(String.valueOf(le1Var.a), false, le1Var.b);
    }
}

package defpackage;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class s2f implements Serializable {
    public final int X;
    public final long Y;
    public final List Z;
    public final uj3 a;
    public final String b;
    public final String c;
    public final String o;

    public s2f(pjc pjcVar) {
        this.a = (uj3) pjcVar.d;
        this.b = (String) pjcVar.e;
        this.o = (String) pjcVar.f;
        this.c = (String) pjcVar.g;
        this.X = pjcVar.b;
        this.Y = pjcVar.c;
        this.Z = (List) pjcVar.h;
    }

    public final String toString() {
        return "VideoConference{owner=" + this.a + ", joinLink='" + this.b + "', conversationId='" + this.c + "', callName='" + this.o + "', participantsCount=" + this.X + ", startedAt=" + this.Y + ", previewParticipantIds=" + ete.p(this.Z) + "}";
    }
}

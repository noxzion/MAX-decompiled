package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public abstract class i89 {
    public static j89 a(byte[] bArr) throws ProtoException {
        try {
            Tasks.MsgDelete msgDelete = (Tasks.MsgDelete) gr8.mergeFrom(new Tasks.MsgDelete(), bArr);
            return new j89(msgDelete.requestId, msgDelete.chatId, msgDelete.chatServerId, cs.f0(msgDelete.messagesId), cs.f0(msgDelete.messagesServerId), !r1g.p(msgDelete.complaint) ? j63.a(msgDelete.complaint) : null, msgDelete.forMe, xhd.g(md4.o, Integer.valueOf(msgDelete.itemTypeId)), msgDelete.notDeleteMessageFromDb);
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }
}

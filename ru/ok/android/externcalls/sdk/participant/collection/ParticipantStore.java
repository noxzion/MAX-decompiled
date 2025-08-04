package ru.ok.android.externcalls.sdk.participant.collection;

import defpackage.ge1;
import defpackage.hhd;
import defpackage.n06;
import defpackage.q2d;
import defpackage.u2d;
import defpackage.v2d;
import defpackage.w2d;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.ConversationParticipantExtensionsKt;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.local.LocalParticipantId;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00102\n\u0010 \u001a\u00060\u001ej\u0002`\u001f¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u0004\u0018\u00010\u00022\n\u0010#\u001a\u00060\u000bj\u0002`\f¢\u0006\u0004\b$\u0010\u000fJ\u001d\u0010%\u001a\u0004\u0018\u00010\u00022\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00152\n\u0010#\u001a\u00060\u000bj\u0002`\f¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00152\n\u0010 \u001a\u00060\u001ej\u0002`\u001f¢\u0006\u0004\b)\u0010*J\u001f\u0010)\u001a\u00020\u00152\u0010\u0010,\u001a\f\u0012\b\u0012\u00060\u001ej\u0002`\u001f0+¢\u0006\u0004\b)\u0010-J\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020+2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b.\u0010/J)\u00103\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0014\u0012\u0012\u0012\b\u0012\u000601j\u0002`2\u0012\u0004\u0012\u00020\u00020000¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u001a2\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u001a2\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b;\u0010:J\u0015\u0010<\u001a\u00020\u00152\u0006\u00108\u001a\u000207¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u0010AJ\u001d\u0010C\u001a\u0004\u0018\u00010\u00022\n\u0010B\u001a\u000601j\u0002`2H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00152\u0006\u0010B\u001a\u000201H\u0002¢\u0006\u0004\bE\u0010FJ3\u0010J\u001a\u001e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00020Hj\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0002`I2\u0006\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010LRx\u0010O\u001af\u0012\u0004\u0012\u00020\u001a\u0012(\u0012&\u0012\b\u0012\u000601j\u0002`2\u0012\u0004\u0012\u00020\u00020Hj\u0012\u0012\b\u0012\u000601j\u0002`2\u0012\u0004\u0012\u00020\u0002`I0Mj2\u0012\u0004\u0012\u00020\u001a\u0012(\u0012&\u0012\b\u0012\u000601j\u0002`2\u0012\u0004\u0012\u00020\u00020Hj\u0012\u0012\b\u0012\u000601j\u0002`2\u0012\u0004\u0012\u00020\u0002`I`N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR8\u0010Q\u001a&\u0012\b\u0012\u000601j\u0002`2\u0012\u0004\u0012\u00020\u001a0Mj\u0012\u0012\b\u0012\u000601j\u0002`2\u0012\u0004\u0012\u00020\u001a`N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010PR(\u0010S\u001a\u0004\u0018\u0001072\b\u0010R\u001a\u0004\u0018\u0001078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR(\u0010W\u001a\u0004\u0018\u0001072\b\u0010R\u001a\u0004\u0018\u0001078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bW\u0010T\u001a\u0004\bX\u0010VR*\u0010Z\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R(\u0010`\u001a\u0004\u0018\u00010\u001a2\b\u0010R\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\ba\u0010]R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010eR\u0014\u0010j\u001a\u00020g8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006k"}, d2 = {"Lru/ok/android/externcalls/sdk/participant/collection/ParticipantStore;", "Lru/ok/android/externcalls/sdk/participant/collection/ParticipantCollection;", "Lru/ok/android/externcalls/sdk/ConversationParticipant;", "initialMe", "Lru/ok/android/externcalls/sdk/id/local/LocalIdMappings;", "localIdMappings", "<init>", "(Lru/ok/android/externcalls/sdk/ConversationParticipant;Lru/ok/android/externcalls/sdk/id/local/LocalIdMappings;)V", "", "iterator", "()Ljava/util/Iterator;", "Lru/ok/android/externcalls/sdk/id/ParticipantId;", "Lru/ok/android/externcalls/sdk/id/ExternalId;", "id", "getParticipantById", "(Lru/ok/android/externcalls/sdk/id/ParticipantId;)Lru/ok/android/externcalls/sdk/ConversationParticipant;", "", "hasOtherParticipants", "()Z", "isEmpty", "me", "Ljue;", "updateMe", "(Lru/ok/android/externcalls/sdk/ConversationParticipant;)V", "participant", "addToActiveSessionRoom", "Lw2d;", "sessionRoomId", "add", "(Lru/ok/android/externcalls/sdk/ConversationParticipant;Lw2d;)V", "Lge1;", "Lru/ok/android/externcalls/sdk/id/InternalId;", "internalId", "containsByInternal", "(Lge1;)Z", "externalId", "getByExternalWithAnyDevice", "getByInternal", "(Lge1;)Lru/ok/android/externcalls/sdk/ConversationParticipant;", "removeByExternal", "(Lru/ok/android/externcalls/sdk/id/ParticipantId;)V", "removeByInternal", "(Lge1;)V", "", "internalIdsSet", "(Ljava/util/Collection;)V", "getParticipants", "(Lw2d;)Ljava/util/Collection;", "", "Lru/ok/android/externcalls/sdk/id/local/LocalParticipantId;", "Lru/ok/android/externcalls/sdk/participant/collection/LocalId;", "getRoomToParticipantsMap", "()Ljava/util/Map;", "getParticipantRoomId", "(Lru/ok/android/externcalls/sdk/ConversationParticipant;)Lw2d;", "Lq2d;", "room", "setActiveSessionRoom", "(Lw2d;Lq2d;)V", "setProposedSessionRoom", "maybeUpdateRoom", "(Lq2d;)V", "oldRoomId", "newRoomId", "onActiveRoomChanged", "(Lw2d;Lw2d;)V", "localId", "getByLocal", "(Lru/ok/android/externcalls/sdk/id/local/LocalParticipantId;)Lru/ok/android/externcalls/sdk/ConversationParticipant;", "removeByLocalId", "(Lru/ok/android/externcalls/sdk/id/local/LocalParticipantId;)V", "roomId", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "getSessionRoomParticipantsMap", "(Lw2d;)Ljava/util/LinkedHashMap;", "Lru/ok/android/externcalls/sdk/id/local/LocalIdMappings;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "roomToIdToParticipantMap", "Ljava/util/HashMap;", "localIdToSessionRoomMap", "<set-?>", "activeRoom", "Lq2d;", "getActiveRoom", "()Lq2d;", "proposedRoom", "getProposedRoom", "value", "activeRoomId", "Lw2d;", "getActiveRoomId", "()Lw2d;", "setActiveRoomId", "(Lw2d;)V", "proposedRoomId", "getProposedRoomId", "Lru/ok/android/externcalls/sdk/ConversationParticipant;", "getMe", "()Lru/ok/android/externcalls/sdk/ConversationParticipant;", "()Ljava/util/Collection;", "participants", "", "getSize", "()I", "size", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class ParticipantStore implements ParticipantCollection {
    private q2d activeRoom;
    private final LocalIdMappings localIdMappings;
    private final ConversationParticipant me;
    private q2d proposedRoom;
    private w2d proposedRoomId;
    private final HashMap<w2d, LinkedHashMap<LocalParticipantId, ConversationParticipant>> roomToIdToParticipantMap = new HashMap<>();
    private final HashMap<LocalParticipantId, w2d> localIdToSessionRoomMap = new HashMap<>();
    private w2d activeRoomId = u2d.a;

    public ParticipantStore(ConversationParticipant conversationParticipant, LocalIdMappings localIdMappings) {
        this.localIdMappings = localIdMappings;
        this.me = conversationParticipant;
        updateMe(conversationParticipant);
    }

    private final ConversationParticipant getByLocal(LocalParticipantId localId) {
        LinkedHashMap<LocalParticipantId, ConversationParticipant> linkedHashMap;
        w2d w2dVar = this.localIdToSessionRoomMap.get(localId);
        if (w2dVar == null || (linkedHashMap = this.roomToIdToParticipantMap.get(w2dVar)) == null) {
            return null;
        }
        return linkedHashMap.get(localId);
    }

    private final LinkedHashMap<LocalParticipantId, ConversationParticipant> getSessionRoomParticipantsMap(w2d roomId) {
        HashMap<w2d, LinkedHashMap<LocalParticipantId, ConversationParticipant>> map = this.roomToIdToParticipantMap;
        LinkedHashMap<LocalParticipantId, ConversationParticipant> linkedHashMap = map.get(roomId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(roomId, linkedHashMap);
        }
        return linkedHashMap;
    }

    private final void onActiveRoomChanged(w2d oldRoomId, w2d newRoomId) {
        ConversationParticipant me2;
        if (hhd.f(oldRoomId, newRoomId) || (me2 = getMe()) == null) {
            return;
        }
        removeByLocalId(ConversationParticipantExtensionsKt.getLocalParticipantIdExt(me2));
        add(me2, newRoomId);
    }

    private final void removeByLocalId(LocalParticipantId localId) {
        ConversationParticipant byLocal = getByLocal(localId);
        if (byLocal != null) {
            this.localIdMappings.removedMappings(byLocal);
        }
        w2d w2dVar = this.localIdToSessionRoomMap.get(localId);
        if (w2dVar == null) {
            return;
        }
        LinkedHashMap<LocalParticipantId, ConversationParticipant> linkedHashMap = this.roomToIdToParticipantMap.get(w2dVar);
        if (linkedHashMap != null) {
            linkedHashMap.remove(localId);
        }
        this.localIdToSessionRoomMap.remove(localId);
    }

    private final void setActiveRoomId(w2d w2dVar) {
        if (hhd.f(this.activeRoomId, w2dVar)) {
            return;
        }
        w2d w2dVar2 = this.activeRoomId;
        this.activeRoomId = w2dVar;
        onActiveRoomChanged(w2dVar2, w2dVar);
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(ConversationParticipant conversationParticipant) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends ConversationParticipant> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void addToActiveSessionRoom(ConversationParticipant participant) {
        add(participant, this.activeRoomId);
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean containsByInternal(ge1 internalId) {
        return getByInternal(internalId) != null;
    }

    public final q2d getActiveRoom() {
        return this.activeRoom;
    }

    public final w2d getActiveRoomId() {
        return this.activeRoomId;
    }

    public final ConversationParticipant getByExternalWithAnyDevice(ParticipantId externalId) {
        LocalParticipantId anyLocalId = this.localIdMappings.getAnyLocalId(externalId);
        if (anyLocalId == null) {
            return null;
        }
        return getByLocal(anyLocalId);
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public ConversationParticipant getByInternal(ge1 internalId) {
        LocalParticipantId localId = this.localIdMappings.getLocalId(internalId);
        if (localId == null) {
            return null;
        }
        return getByLocal(localId);
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public ConversationParticipant getMe() {
        return this.me;
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public ConversationParticipant getParticipantById(ParticipantId id) {
        LocalParticipantId localId = this.localIdMappings.getLocalId(id);
        if (localId == null) {
            return null;
        }
        return getByLocal(localId);
    }

    public final w2d getParticipantRoomId(ConversationParticipant participant) {
        return this.localIdToSessionRoomMap.get(ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant));
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public Collection<ConversationParticipant> getParticipants() {
        return getParticipants(this.activeRoomId);
    }

    public final q2d getProposedRoom() {
        return this.proposedRoom;
    }

    public final w2d getProposedRoomId() {
        return this.proposedRoomId;
    }

    public final Map<w2d, Map<LocalParticipantId, ConversationParticipant>> getRoomToParticipantsMap() {
        return this.roomToIdToParticipantMap;
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public int getSize() {
        return getParticipants().size();
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection
    public boolean hasOtherParticipants() {
        return size() > 1;
    }

    @Override // ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection, java.util.Collection
    public boolean isEmpty() {
        return getParticipants().isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<ConversationParticipant> iterator() {
        return getParticipants().iterator();
    }

    public final void maybeUpdateRoom(q2d room) {
        w2d w2dVar = this.activeRoomId;
        v2d v2dVar = room.a;
        if (hhd.f(w2dVar, v2dVar)) {
            this.activeRoom = room;
        }
        if (hhd.f(this.proposedRoomId, v2dVar)) {
            this.proposedRoom = room;
        }
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void removeByExternal(ParticipantId externalId) {
        LocalParticipantId localId = this.localIdMappings.getLocalId(externalId);
        if (localId == null) {
            return;
        }
        removeByLocalId(localId);
    }

    public final void removeByInternal(ge1 internalId) {
        LocalParticipantId localId = this.localIdMappings.getLocalId(internalId);
        if (localId == null) {
            return;
        }
        removeByLocalId(localId);
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super ConversationParticipant> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setActiveSessionRoom(w2d id, q2d room) {
        setActiveRoomId(id);
        this.activeRoom = room;
    }

    public final void setProposedSessionRoom(w2d id, q2d room) {
        this.proposedRoomId = id;
        this.proposedRoom = room;
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return n06.D(this);
    }

    public final void updateMe(ConversationParticipant me2) {
        add(me2, this.activeRoomId);
    }

    /* renamed from: add, reason: avoid collision after fix types in other method */
    public boolean add2(ConversationParticipant conversationParticipant) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Collection<ConversationParticipant> getParticipants(w2d sessionRoomId) {
        return getSessionRoomParticipantsMap(sessionRoomId).values();
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) n06.E(this, tArr);
    }

    public final void add(ConversationParticipant participant, w2d sessionRoomId) {
        this.localIdMappings.addMappings(participant);
        getSessionRoomParticipantsMap(sessionRoomId).put(ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant), participant);
        this.localIdToSessionRoomMap.put(ConversationParticipantExtensionsKt.getLocalParticipantIdExt(participant), sessionRoomId);
    }

    public final void removeByInternal(Collection<ge1> internalIdsSet) {
        Iterator<T> it = internalIdsSet.iterator();
        while (it.hasNext()) {
            removeByInternal((ge1) it.next());
        }
    }
}

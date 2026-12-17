package baytalhekma;

public class Library {
    private final LibraryItem[] items =  new LibraryItem[10];
    private final Member[] members =  new Member[10];
    private int countMembers = 0;
    private int countItems = 0;

    public LibraryItem findItem(int id){
        for(int i = 0; i < countItems; i++){
            if(id == items[i].getCatalogueId()){
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id){
        for(int i = 0; i < countMembers; i++){
            if(id == members[i].getMembershipId()){
                return members[i];
            }
        }
        return null;
    }

    public boolean addItem(LibraryItem item){

        if(item == null){
            System.out.println("Cannot add item: item is missing.");
            return false;
        }

        if(countItems == items.length){
            System.out.println("Cannot add item: the library is full (" + items.length + " items).");
            return false;
        }

        if(findItem(item.getCatalogueId()) != null){
            System.out.println("Cannot add item: ID " + item.getCatalogueId() + " already exists.");
            return false;
        }

        if(item.getCatalogueId() <= 0){
            System.out.println("Cannot add item: ID must be a positive number.");
            return false;
        }

        if(item.getTitle() == null || item.getTitle().isBlank()){
            System.out.println("Cannot add item: title cannot be blank.");
            return false;
        }

        items[countItems] = item;
        countItems++;
        return true;
    }

    public boolean registerMember(Member member){

        if(member == null){
            System.out.println("Cannot add member: member is missing.");
            return false;
        }

        if(countMembers == members.length){
            System.out.println("Cannot add member: the member register is full.");
            return false;
        }

        if(findMember(member.getMembershipId()) != null){
            System.out.println("Cannot add member: ID " + member.getMembershipId() + " already exists.");
            return false;
        }

        if(member.getMembershipId() <= 0){
            System.out.println("Cannot add member: ID must be a positive number.");
            return false;
        }

        if(member.getName() == null || member.getName().isBlank()){
            System.out.println("Cannot add member: name cannot be blank.");
            return false;
        }

        members[countMembers] = member;
        countMembers++;
        return true;
    }

    public boolean borrowItem(int memberId, int itemId){
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if(member == null){
            System.out.println("Cannot borrow: member " + memberId + " does not exist.");
            return false;
        }

        if(item == null){
            System.out.println("Cannot borrow: item " + itemId + " does not exist.");
            return false;
        }

        if(!item.isAvailable()){
            System.out.println("Cannot borrow: item " + itemId + " is already borrowed by member " + item.getBorrowerId() + ".");
            return false;
        }

        if(!member.canBorrow()) {
            System.out.println("Cannot borrow: member " + memberId + " has reached the limit of " + member.getBorrowingLimit() + " items.");
            return false;
        }

        if(!item.borrowBy(memberId)){
            System.out.println("Cannot borrow: the item could not be assigned to member " + memberId + ".");
            return false;
        }

        member.addBorrowed();
        return true;
    }

    public double returnItem(int memberId, int itemId, int daysLate){
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if(member == null){
            System.out.println("Cannot return: member " + memberId + " does not exist.");
            return -1;
        }

        if(item == null){
            System.out.println("Cannot return: item " + itemId + " does not exist.");
            return -1;
        }

        if(daysLate < 0){
            System.out.println("Cannot return: late days cannot be negative.");
            return -1;
        }

        if(item.getBorrowerId() != memberId){
            if(item.isAvailable()){
                System.out.println("Cannot return: item " + itemId + " is not borrowed by anyone.");
            }
            else{
                System.out.println("Cannot return: item " + itemId + " is held by member " + item.getBorrowerId() + ", not member " + memberId + ".");
            }
            return -1;
        }

        item.returnBy(memberId);
        member.removeBorrowed();
        return item.calculateLateFee(daysLate);
    }

    public void displayItems(){
        if(countItems == 0){
            System.out.println("No items in the library yet.");
            return;
        }

        System.out.println("Items: " + countItems);
        for(int i  = 0; i < countItems; i++){
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers(){
        if(countMembers == 0){
            System.out.println("No members registered yet.");
            return;
        }

        System.out.println("Members: " + countMembers);
        for(int i = 0; i < countMembers; i++){
            System.out.println(members[i].getSummary());
        }
    }
}
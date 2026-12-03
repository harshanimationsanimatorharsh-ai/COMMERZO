package com.commerzo.app.data.repository.content

/** One OCR page from the supplied Accountancy source. Raw OCR is archival, not student-ready. */
data class AccountancySourcePage(val pdfPage: Int, val text: String)

/** COMMERZO source archive: Model question papers and Partnership Basics. Pages 1-36.
 * OCR is not fully proofread. Do not display to students until page-level verification.
 */
object AccountancySourceArchivePart1 {
    val pages: List<AccountancySourcePage> = listOf(

        AccountancySourcePage(
            pdfPage = 1,
            text = """S Book-Keeping and Accountancy : Class XII
ce ee
Model Question Paper 2027 : Set—I |
ee ee es eee
Time : 3 Hrs.| {M. M. : 80
a
Instructions :
(i) All questions are compulsory.
(ii) Q. Nos. 1 to S.are Objective Questions, which include Multiple choice
questions 6 marks, Fill in the blanks 6 marks, True/False 6 marks,
Match the Columns 7 marks and Answer in one word/sentence
7 marks.
(iii) Q. No. 6 to 15 are Very Short Answer Type Questions. 2 marks are
allotted to each question.
(iv) Q. No. 16 to 19 are Short Answer Type Questions. 3 marks are
allotted to each question.
(v) Q. No. 20 to 23 are Long Answer Type Questions. 4 marks are
allotted to each question.
(vi) Options are given in all questions except objective questions.
—
Q. 1. Multiple Choice Questions : 1x6=6
@) The maximum number of members in a partnership firm
must be :
(a) 100 (b) 50
| (c) 200 (d) 75.
(ii) Excess of actual profit over normal profit is called :
(a) Average Profit (b) Normal Profit
(c) Contingent Profit (d) Super Profit.
(iii) On retirement/death of a partner his capital account will
be credited with :
(a) goodwill of firm
(b) remaining partner’s share of goodwill
(c) his share of goodwill
(d) old goodwill.
| (iv) Interest rate on calls in arrears as per table ‘F’ is :
(a) 15% (b) 8%
| (c) 10% (d) 12.
(v) Which ratio provide information critical to long-run
| operation of the firm ?
| (a) Liquidity (b) Activity
(c) Solvency (d) Profitability.
(vi) To which activity payment of dividend belong ?
(a) Operating activity (b) Investment activity
(c) Financing:activity (d) Bad Debts.
Ans. (i) (b), (ii) (4), ii) (©), (iv) (c), (v) (6), (vi) (©).
oe"""
        ),
        AccountancySourcePage(
            pdfPage = 2,
            text = """& 4 Accountancy + Class XI! (2027) |
Q. 2. Fill in the Blanks : 1x 6=6
(() eee account is also prepared in fixed capital method.
(ii) Change in profit-loss ratio of partners result im the ....---er*
of partnership firm.
(iii) Life insurance reserve fund is transferred tO were
account. |
(iv) On the winding up of a cOMpany wees shareholders
are returned the capital first.
(v) The annual reports of a company are issued tO its .e-eeeeere +
(vi) Ratio analysis iS @ esses expression of relationship
between two items.
. ‘Ans. (i) Partner’s Current Account, (ii) Reconstitution,
(iii) Partner’s Capital account/Current account, (iv) Preference,
(vy) Shareholders, (vi) Quantitative.
Q. 3. True/False : 1x*6=6
(i) Partnership agreement is always in writing.
(ii) Interest on partner’s drawings is a charge against profits.
(iii) Revaluation account is a real account. |
(iv) On dissolution of a firm, bank overdraft is transferred to bank |
account. |
() Paid up capital can exceed called up capital. |
(vi) Debenture is a part of owned capital.
Ans. (i) False, (ii) False, (iii) False, (iv) Fal
(vi) False. » Gv) False, (¥) False,
Q. 4. Match the Followings :
7 ” : 1 =
e ne on drawings (@ Third party x7=7
a eed on Revaluation (b) Long-term loan
ii) First payment after dissolution(c) Financial activi
(iv) Authorised Capital d ivity
(v) Debentures (d) Product Method
(e) a the debit side of capital
(vi) Purchase of fixed asset econ |
(vii) Redemption of Shares e Mens, of Association
Meee OS a.
os (vi) > @), (vii) > ©) » (ili) — (a), Gv) > (9, (%) > ©)
. 5. Answer i X |
@ When are One Word/Sentence :
7 are partner’s current 1x7=7)
(ii) The change in the value of Secount opened? |
i + of assets sa ie, a
(iii) a ai in which account ? & liabilities on reconstitution
f a new partner. bri es
distri ‘ rings pre i 4
iom is the *
made ? payment of
e? the deceased partner’s share
|
|"""
        ),
        AccountancySourcePage(
            pdfPage = 3,
            text = """ageN
Model Question Paper 2027 : Set-l 7 j
‘ (y) The part of share capital which is called at the time of winding
up of a-company is called.
(vi) What is consideration of debentures called ? .
(vii) Every company shall prepare its balance sheet according to
which schedule of the Company Act, 2013 ? 5
Ans. (i) Partner’s current account is opened when partner’s
capital is fixed, (ii) Revaluation account, (iii) Among old
partners in sacrificing ratio, (iv) Legal heir, (¥) Reserve
Capital, (vi) Interest, (vii) Schedule III.
Q. 6. What is Profit & Loss Appropriation Account ? 2
Ans. See on Page No. 30, Answer for Question No. 5.
Or
Write any two differences between fixed capital method and
fluctuating capital method.
‘Ans. See on Page No. 31, Answer for Question No. 3.
Q. 7. What is sacrificing ratio ? 2
Ans. See on Page No. 44, Answer for Question No. 1.
Or
Write any two characteristics of goodwill.
‘Ans. See on Page No. 52, Answer for Question No. 7.
Q. 8. What is meant by legal representative ? 2
‘Ans. See on Page No. 72, Answer for Question No. 7.
Or
X, Y and Z are partners in the ratio of 3: 2: 1. X retires and
his share is taken up by Y and Z in the ratio of 3 : 2. Calculate new
profit sharing ratio.
Ans. See on Page No. 76, Answer for Question No. 2.
Q. 9. Explain dissolution of firm by notice ? 2
Ans. See on Page No. 84, Answer for Question No. 5.
Or
Write any two conditions/circumstances for compulsory
dissolution of a firm.
Ans. See on Page No. 85, Answer for Question No. 5.
Q. 10. “Company has a perpetual succession”. Explain. 2
Ans. See on Page No. 101, Answer for Question No. 2.
Or
What is meant by share capital ?
Ans. See on Page No. 102, Answer for Question No. 9.
Q. ul. Mahajan Ltd. issued 30,000 equity shares of = 10 each
to the public. The whole amount was received in a lumpsum. Pass
necessary journal entries in the Books of Company. 2
‘Ans. See on Page No. 111, Answer for Question No. 3.
Or
What is meant by forfeiture of shares ?
Ans. See on Page No. 102, Answer for Question No. 7.
—————— FT Ry ee MRR"""
        ),
        AccountancySourcePage(
            pdfPage = 4,
            text = """\
Bel Accountancy : Class XII (2027)
BS ro. 12. What do you mean by Zero coupan rate debenture ? 2 |
Ans. See on Page No. 123, Answer for Question No. 11. |
Or
Kamal Ltd. issued 8,000, 13% Debentures of ¢ 100 each. All the |
amount was duly received in lumpsum. Pass journal entries. |
Ans. See on Page No. 129, Answer for Question No. 1. |
Q. 13. Write any two points of nature of Financial Statements, |
2
Ans. See on Page No. 136, Answer for Question No. 4. |
Or
Explain any two objects of financial statement of a company.
Ans, See on Page No. 137, Answer for Question No. 8. |
Q. 14. What is Quick ratio ? 2
Ans. See on Page No. 146, Answer for Question No. 3. |
Or
What is meant by current ratio ?
Ans. See on Page No. 146, Answer for Question No. 7.
Q. 15. What is meant by cash equivalent ? 2
Ans. See on Page No. 159, Answer for Question No. 3.
Or
Write any two objects of cash flow statement ? |
Ans. See on Page No. 160, Answer for Question No. 6.
Q. 16. Under what circumstances a partner can retire from the |
Partnership firm ? 3 |
Ans. See on Page No. 73, Answer for Question-No. 2. |
Or |
Distinguish between sacrificing ratio and gaining ratio. |
Ans. See on Page No. 74, Answer for Question No. 2. |
Q. 17. Mention the characteristics of ordinary shares. 3
Ans. See on Page No. 102, Answer for Question No. 2.
Or
Write the objectives of Prospectus. |
Ans. See on Page No. 105, Answer for Question No. 11, |
Q. 18. Write any three differences between a Shareholder anda |
debentureholder ? 3 |
Ans. See on Page No. 125, Answer for Question No. 2. |
Or
A company purchased a machinery from XYZ Ltd. for Z 99,000.
_ purchase price was paid by issuing 11% debentures of = 100 each
at par.
Give necessary journal entries,
Ans. See on Page No. 132, Answer for Question No. 6.
Q. 19. Write any three benefits of cash flow statement. 3
Ans. See on Page No. 162, Answer for Question No. 1.
|"""
        ),
        AccountancySourcePage(
            pdfPage = 5,
            text = """Model Question Paper 2027 : Set-II i
: ¥ Or
Write three examples of cash inflows by financing activities,
Ans. See on Page No. 163, Answer for Question No. 3.
Q. 20. Sanjeev and Nahar share Profits and losses in the ratio of
2:1. From January Ist, 2016, they admit Jain into their firm who is
to be given a share of 1/10 of the Profits with a guaranteed minimum
of & 25,000. Sanjeev and Nahar Continue to share profits as before but
agree to bear any deficiency on account of guarantee to Jain in the
ratio of 3 : 2 respectively. The Profit of the firm for the year ending
December 31, 2016 amounted to 7 1,20,000. Prepare Profit & Loss
Appropriation Account. 4
Ans. See on Page No, 40, Answer for Question No. 12.
Or
Write any four characteristics of Partnership.
Ans. See on Page No. 32, Answer for Question No. 5,
Q. 21. What are the main rights acquired by a new Partner 24
| Ans. See on Page No. 54, Answer for Question No. I.
Or
Calculate the value of Goodwill at three years purchase of an
average profit of five years. Profit and Loss for last five years are as
follow—2014 Profit = 20,000, 2015 Profit = 15,000, 2016 Loss = 13,000,
2017 Profit = 30,000 and 2018 Profit % 38,000.
Ans. See on Page No. 62, Answer for Question No. 11.
| Q. 22. Anil had 25 shares of TRS Ltd. of & 100 each. Anil paid
% 20 on application but could not pay & 30 on allotment and % 20 on
| first call. His shares Were forfeited after first call. Give journal entry
| for forfeiture. 4
Ans. See on Page No. 117, Answer for Question No. 13.
Or
Write the procedure of forfeiture of shares.
Ans. See on Page No. 107, Answer for Question No. 3.
Q. 23. Write the utilities or importance of financial statements.
4
Ans. See on Page No. 140, Answer for Question No. 2.
Or
| Explain the limitations of financial statements.
| Ans. See on Page No. 142, Answer for Question No. 4,
| Model Question Paper 2027 : Set—II
Q. 1. Multiple Choice Questions : 1x6=6
(i) Interest on partners drawings in the absence of Partnership
deed :
' (a) 6% (b) 10%
(c) 8% (d) No interest,"""
        ),
        AccountancySourcePage(
            pdfPage = 6,
            text = """———
Model Question Paper 2027 : Set—II
Q. 1. Multiple Choice Questions : 1x6=6
(i) Interest on partners drawings in the absence of partnership
deed :
(a) 6% (b) 10%
(c) 8% (d) No interest.
eae"""
        ),
        AccountancySourcePage(
            pdfPage = 7,
            text = """=_
|
a a Accountancy * Class XI (2027)
(ii) Super profit is: e ;
(a) ‘Abnormal Profit
(b) Normal Profit |
(c) Contingent Profit |
(d) Excess of average profit over expected profit. |
(ii) A, B & C are partners in the ratio of z, 3, 2 B retires,
The new profit & loss sharing ratio will be : |
(a) 2:2 (by 1: 1 |
() 1:2 (d) 2:1. |
iv) At the ti HT ; A
(iv) 7 Pie of shares the share capital account |
(a) Face Value (b) Called up Am
P © Paid up Value (d) Issued a.
vy) Oo auidity are primarily measures of return ? |
(@) Debt ° (b) Activity
. d) Profitabili
(vi) on flow statement is winch onan: |
a) Accounting Standard-3 ) i
(c) Accounting Sard 115 @ Accounting Standard-6/10 |
Ans. (1) (d), Gi) (d), (iti) (4 ( ) Accounting Standard- 12/26. |
Q. 2. Fill in the Blanks » (d), (iv) (b), (v) (b), (vi) (a). |
(i) In fixed capi , |
pital meth F 1x6= |
7 peta a akg the capital accounts always howe |
. : |
cece Of @ partnership i |
(iii) — ig partners. ership is the change in relationship |
e absence of any i i
i = y informati isti
acquire ret ion, the existi .
(iv) Security per anh i partners share in ie Partners will |
(v) Unclaimed divi cesseeeeeeenmneeeees MAUUE wrsreerne PANO,
‘ af vidend is sh re of profit. |
Ans iM Credit, Gi) Reconstitution, ( -
, (iv) i f ion, (iii |
us, ree Gv Capt, () Liaity, {fi Old profit sharing
@ Preparation ¢ " |
ae of partnershi| is
Gi) In absence cea ership deed is compulso 1x 6=6
(ii) Goodwill i agreement, a partner i oA |
(iv) Dissolution : tt asset. r is entitled to a salary.
of firm :
partnership. necessarily i
Re The right of surrend involves dissolution of |
vi) De ler of A
ebentureholders are th shares is enjoyed b: |
Ans. (i) False, (ii the owners of a y shareholder. |
(Vi) False. (ii) False, (iii) Tru company.
e, (iv) True, (v) True |
ee |"""
        ),
        AccountancySourcePage(
            pdfPage = 8,
            text = """x
Q. 4. Match the Followings : , 1x7=7
(i) Preparation of partnership (a) At book value
deed
(ii) Admission of new partner (b) Owners of Company
(iii) The asset are shown in (c) Is not compulsory
realisation account
(iv) Shareholders (d) Sale of goods
(v) Transfer through delivery (e) Sacrifice by old partners
(vi) Cash from operating activities (6 Financial activity
(vii) Issue of shares (g) Bearer debenture
. Ans. (i) —> (c), Gi) > (¢), Gil) > @), (iv) > (b), (v) > (8),
wi) > (d), (vil) > (.
Q. 5. Answer in One Word/Sentence : ; _ ix 7=7
(i) Which account is also prepared alongwith capital account in
fixed capital method ? _
(ii) The difference between the old and new ratio Is called.
(iii) The excess of actual profit over normal profit is called.
(iv) On a death of partner his claim is transfer to whom ?
(v) What type of receipts is the premium received on shares ?
(vi) Which type of debentures can be transferred by more
delivery ?
(vii) Capital reserve is created out of which type of profit ?
| Ans. (i) Partner’s current account, (ii) Sacrificing ratio,
| (iii)’ Super profit, (iv) Legal heir, (v) Capital receipt, (vi)
Bearer debenture, (vii) Capital profit.
Q. 6. What is partnership deed ? 2
Ans. See on Page No. 30, Answer for Question No. 6.
| Or
Write any two characteristics of partnership.
Ans. See on Page No. 32, Answer for Question No. 5.
Q. 7. Give two reasons for reconstitution of partnership firm. 2
Ans. See on Page No. 44, Answer for Question No. 2.
Or
Write the meaning of goodwill.
Ans. See on Page No. 51, Answer for Question No. 5.
Q. 8. What is meant by expulsion of partner ? 2
Ans. See on Page No. 72, Answer for Question No. 6.
Or
Anu, Vanu and Tanu are partners in the ratio of 4 : 3: 2. Anu
retires. Vanu and Tanu decide to share future profits in the ratio of
5: 3. Calculate Gaining Ratio.
Ans. See on Page No. 75, Answer for Question No. }.
Q. 9. What is meant by dissolution of partnership ? 2
Ans. See on Page No. 83, Answer for Question No. 2."""
        ),
        AccountancySourcePage(
            pdfPage = 9,
            text = """|
|
iksha Adhyayan Accountancy : Class XIi (2027) |
rq" Pari |
What is realisation NT Ane for Question No. 1.
Ans. See on Page a by ‘Share’ ? : 2 |
Q. 10. What is meal 101, Answer for Question No. 1.
‘Ans. See on Page No. 191, Or |
|
. in advance ? ; |
What is a“ OO, Answer for Question No. 5. |
Ans. See cs 3B ved 20,000 equity shares of = 10 each. All the
Q. A teed in lump-sum. Give necessary journal entries,
. .
ee See on Page No. 110, ihe for Question No. 2. |
Ir
i ital ? |
is meant by authorised capital :
ao on Page No. 102, Answer for Question No. 6.
Q. 12. Explain the type of debentures from the point of view of |
ae os See on Page No. 122, Answer for Question No. 2. |
Or
Shreyas Ltd. issued 10,000 debentures of € 100 each. The public |
applied for 9,000 debentures which were fully allotted. All the money |
was received in lump-sum.
Give necessary journal entries in the books of Shreyas Ltd. |
Ans. See on Page No. 129, Answer for Question No. 2. |
Q. 13. Explain the meaning of financial statement. |
Ans, See on Page No. 136, Answer for Question No. 2. |
Or
Write any two limitations of financial statements. |
Ans. See on Page No. 137, Answer for Question No. 7.
Q. 14. What is meant by gross profit ratio ? 2
Ans. See on Page No. 146, Answer for Question No. 2.
Or
What is net profit ratio ? |
Ans. See on Page No. 147, Answer for Question No. 8.
Q. 15. What is cash flow ? 2
Ans. See on Page No. 159, Answer for Question No. 2.
Or
What is meant by financing activities 2
ied on Page No. 159, Answer for Question No. 4. |
ae a : lee any two methods of payment of the amount due
z 3 |
Ans. See on Page No. 73, Answer for Question No. 1. |
Or
Aj +
firm. 0 gta er Sujeet are partners. Mahesh retires from the |
® © 6,00,000 are payable to him. The amount due to
|"""
        ),
        AccountancySourcePage(
            pdfPage = 10,
            text = """Mahesh will be paid in four yearly instalments with interest @ 12%
p.a. on the unpaid balance.
Ans. See on Page No. 76, Answer for Question No. 4.
Q. 17, State the characteristics of preference shares. 3
Ans. See on Page No. 102, Answer for Question No. 1
Or
Write the effects of forfeiture of shares.
‘Ans. See on Page No. 105, Answer for Question No. 14.
Q. 18. Write any three differences between shares and
debentures. 3
Ans. See on Page No. 125, Answer for Question No. 2.
Or
XYZ Industries Ltd. issued 2,000, 10% debentures of % 100 each
at a premium of % 10 per debenture payable as follows :
On application srmnnnennsnnnnne € 50
On allotment .sorcssesscsesssessneseeeneee © 60
All the amounts were received on time. Pass the journal entries
in the books of company.
‘Ans. See on Page No. 131, Answer for Question No. 5.
Q. 19. Write examples of cash inflows. 3
‘Ans. See on Page No. 160, Answer for Question No. 2.
Or
Write the advantages of preparing cash flow statement.
‘Ans. See on Page No. 162, Answer for Question No. |
Q. 20. A, B and C are partners in a firm in the ratio of 5: 3 : 2.
‘A personally guaranteed C that his share of profit, after providing
interest on capital @ 10% p.a., would not be less than & 22,500. The
capitals of A, B and C were & 1,20,000, % 75,000 and % 60,000. The
profit of the firm before providing interest on capital is & 1,19,250.
Prepare Profit & Loss Appropriation Account. 4
‘Ans. See on Page No. 39, Answer for Question No. 11
Or
State the rules applicable in absence of partnership deed.
‘Ans. See on Page No. 33, Answer for Question No. 3.
Q. 21. Write the reasons for admission of a new partner in an
existing partnership firm. 4
‘Ans, See on Page No. 52, Answer for Question No. 1.
Or
‘The capital of a firm is € 1 lakh (& 1,00,000) and it earns an
average annual profit of & 20,000. The normal rate of profit in this
type of business is 10%. If goodwill be equal to capital value of super
profit, calculate the goodwill of the firm.
‘Ans, See on Page No. 61, Answer for Question No. 9.
Q. 22. Jaiswal Ltd. forfeited 30 shares of @ 10 each fully called
up held by a shareholder for non-payment of allotment money t4"""
        ),
        AccountancySourcePage(
            pdfPage = 11,
            text = """'”—_ 1
|
+ Class XII (20: |
Priksha Adhyayan Accountened 2027)
a wT of ©3 per share. He has paid the application
per share and final cl ro share were reissued to Goldl for its face
money of 3 fe as nal enres for the Forfeiture and reissue of
ane «No. 119, Answer for Question No. 17.
"ans. See on Page No.
Or |
e lity shares. |
een Preference shares and Equi
Q. 23. State the objectives of fnancll statement ; 4 |
‘Ans. See on Page No. 139, Answer for Question No.
Or
Classify the following items under major heads and sub-hends : |
Patents, Furniture, Trade Payable.
‘Ans. See on Page No. 143, Answer for Question No. 6. |
+ Seco kev ieree—eseeere
Model Question Paper 2027 : Set—III
_Model Question Paper 2027 : Set—TN |
Q. 1. Multiple Choice Questions : 1x6=6
(i) Preparation of financial statement of a company is : |
(@) Voluntary (b) Compulsory |
(6) Not essential (@) None of these |
) (ii) When shares are forfeited we debited : |
(@) Share forfeited a/c (b) Bank a/c |
() Shareholder’s personal a/c (d) Share capital a/c.
(iii) At the time of dissolution of firm the undistributed profit
and reserve are transferred to :
(a) Cash a/c (b) Bank a/c |
ee 2 Partner’s Capital a/c (d) P/L alc.
(iv) In case of retirement of a partner, in what i
Progen neeurement of 2p proportion is
(a) Old Profit Sharing Ratio (b) Sacrificing Ratio
Pt Fremaricterne (4) None of these.
(¥) On admission of a partner, general resi a
i] the od alace sheet is transferred tow PPearing in
. 'artner’s Capital a/e (b) New Partner’s Capit
- tal a/
(oi 2 Ot Rater’ Capital le (8) None of these. |
D absence i E
capital is allowed ‘rtnership deed, interest on partner's
(a) 6% |
(b) 10%
(6) 12%
(d) Not allowed,
Aas. (i) (b), (ii) (4), (ii
0.2. Film the Bans, © ©. 0) ©, Cw) ()
() ‘Cash’ includes cash and ....... 1x6=6
(i) The shares of on
erwnnne COMPANY are transferable, |
|
|"""
        ),
        AccountancySourcePage(
            pdfPage = 12,
            text = """Model Question Raper 2027 : Set-Itl “15
(iii) Retirement or death ‘of a partner also leads t0 semen of
a partnership firm.
(iv) -ascatonece type of goodwill fetches highest value.
(©) On the admission of a new partner increase in the value of
assets is credit iM nse «
(vi) In the absence of a partnership deed the distribution of Profil
Loss between partners is done im the nr» Fatio.
‘Ans. (i Cash equivalent, (ji) Public, (iii) Reconstitution,
(ivy Cat, (v) Revaluation, (vi) Equal.
Q. 3. True/False : 1%6=6
(H Cash management is not cash flow.
(i) High operating ratio is considered always better.
(iii) Trade marks are treated as current assets.
(iv) Debenture is a part of owned capital
(v) Revaluation account is a real account.
(ui) The Partnership Act 1932 is applicable in partnership firm.
‘Ams. (i) False, (i) False, (il) False, (iv) False, (¥) False,
(vi) True.
Q. 4. Match the Followings : 1x757
(@ Proprietory fund (a) Return on Debentures
(ii) Discount:on Issue of (b) Bank Loan
Debentures
(iii) A Company has a Perpetual (c) Proprietory Ratio
(iv) Fixed Interest Rate (d) Fictitious Assets
(v) External Liability of Firm (e) No Interest is Paid on
Capital
(vi) Average Profit (f) Permanent
(vii) In Absence of Partnership (g) Capital Employed
deed
see i) > (0), > (2), Gil) > Ds GH) > @, FO
(i) > @, Wid > ©
Q. 5. Answer in One Word/Sentence = 1x7=7
G} Cash paid to acquire fixed asses is which ®YPE of activity ?
(ii) The balance of shares forfeiture ‘account is transferred to which
| account ?
| (iit) The profit sharing ratio of A, B and C is 5/10 : 6/20 : 4/20.
| What will be the new profit sharing ratio if C retires ?
(iv) Which type of shares are given priority in the payment of
dividend ?
| (v) Which type of goodwill is always changed ?
(vi) The provisions of ‘whieh act applies in the absence of
| partnership deed ?
| (vil) How much interest is payable on the loan of a partner in the
absence of partnership deed ?"""
        ),
        AccountancySourcePage(
            pdfPage = 13,
            text = """14 [ Porksha Adhyayan sean {Class xi Qo |
| Investing activity, Gi) Capital Reserve
(vi) Indian Partnership Act, 1932, (vii) 6% p.a. wit)
Q. 6 Apoorv withdraws & 3,000 at the end of each Month fry
business for personal use. Calculate interest on Apoory’s drawings ® |
®
oe ‘Avs, See on Page No. 34, Answer for Question No. 2 t
Or
Define Partnership. a
Ans, See on Page No. 30, Answer for Question No. 2. ’
Q. 7. Golu and Dheeru are partners in a firm sharing Profits j,
ratlo of : 3. They admit Sarvesh a5 a new partner for 1/7 share 8
the prof. The new profit sharing ratio will be 4: 2: 1. Calculate gt
sacrificing ratio of Golu and Dheeru. 2
‘Ans. See on Page No. 59, Answer for Question No. 3.
Or
Anil and Vishal are partners sharing profits in the ratio of 3 22
‘They admitted Sumit as a new partner for 1/5 share in future Profits of
the firm. Calculate new profit sharing ratio of Anil, Vishal and Sumit,
Ans. See on Page No. 60, Answer for Question No. 6.
Q.8.A, Band C are partners in the ratio of 3: 4:2. B retires,
vlad Profit-loss sharing ratio of A and C is 5 : 3. Calculate gaining |
5 2
Ans. See on Page No. 77, Answer for Question No: 5.
Or
On retirement of partner, why is gaining ratio calculated ? id
Ae Esey Page No. 72, Answer for Question No. 2.
). 9. Write any two cit i
for dissolution ct rh circumstances when a court can issue —_
Ams. See on Page No. 86, Answer for Question No. 7.
Or |
Write ditte aa
partaer difference between dissolution of firm and dissolution of
Ams. See on Page No. 85, Answer for Question No
, t 3.
Q. 10. Pramod Ltd. invited applicati issuing it
on apreca MA8 Premium of 1%. The ful amnesty |
lication, t ot tyable
hire spt The issue was fully subscribed. Pass necessary journal 3
Ams. See on Page No. 111, Answer for Question No. 4, ;
7
“Company has Perpetual succession.” Expl: [
.” lain,
Ans. See on Page No. 101, Answer for Question No. 2. |
Q IL. Write the effect of forfeiture of shares on shareholders, |
Ans. See on Page No. 101, Answer for Question No, 4. > |
iiiieeameeee tee"""
        ),
        AccountancySourcePage(
            pdfPage = 14,
            text = """rages
Model Question Paper 2027: set-in | 47
Or
What is uncalled capital ?
Ans. See on Page No. 102, Answer for Question No. 8.
Q. 12. What is meant by a debenture ? 2
Ans. See on Page No. 122, Answer for Question No. 1
Or
Shreyas Ltd. issued 10,000 debentures of % 100 each. The public
applied for 9,000 debentures which were fully allotted. All the money
‘was received in lump-sum,
Give necessary journal entries in the books of ‘Shreyas Ltd.
Ams. See on Page No. 129, Answer for Question No. 2.
Q. 13. Which statements are included in financial statement ?
2
Ans. See on Page No. 136, Answer for Question No. 3.
Or
Write any two characteristics of financial statement.
Ans. See on Page No. 137, Answer for Question No. 9.
Q. 14. Liquid Quick Ratio= 1:1
Current Assets = & 1,00,000
Current Liabilities = = 50,000
Find out the value of stock. 2
Ans. See on Page No. 155, Answer for Question No. 10.
Or
Calculate liquidity ratio from the following information :
Current liabilities = % 50,000, Current assets = % 80,000,
Inventories = 7 20,000, Prepaid exp. = 7 10,000.
| Ans. See on Page No. 155, Answer for Question No. 11
Q. 15. When does investment becomes cash equivalent ? 2
Ans. See on Page No. 160, Answer for Question No. 7.
Or
What is cash flow statement ?
Ans. See on Page No. 160, Answer for Question No. 5.
| Q 16. How to calculate the amount payable to retired
partner ? 3
‘Ans. See on Page No. 74, Answer for Question No. 1
Or
Abhi, Somya and Rati are partners in a firm in the ratio of
3:2: 1. Their Balance Sheet on 31% March, 2015 is as under :
Balance Sheet as on 31-03-2015.
| Liabilities Amount
z z
| Bank Overdraft 5,000 | Cash 10,000
Bills Payable 7,000 | Debtors 20,000
| Creditors 8,000 | Stock 20,000"""
        ),
        AccountancySourcePage(
            pdfPage = 15,
            text = """748" | Accountancy : Class xi 2027)
Copia Rotor 20,000
‘pital
con 30,000 | Machine 10%
Somya 20,000
Rati 10,000}
80,000 40,000
Rati retires on 31" March, 2015 on the following terms :
()) Reduce the value of machine by 10% and stock by 15%,
AG) Create 9 provision for bad debts reserve on debtors soy,
(i) Create a provision for discount reserve on ereditors Soy,
Prepare Revaluation Account.
Ans. See on Page No. 79, Answer for Question No. 9.
0. 17, Describe the purposes for which a company can use the
amount of securities premium. 3
‘Ams. See on Page No. 103, Answer for Question No. 3.
Or
A company issued 20,000 equity shares (@ 10 each) at 2 12 each,
‘The amounts were paid as follows :
Application—& 2
Allotment— 5 (including premium)
1st & final call 5
AT ant money was duly received. Give journal entries in the
books of the company.
Oe See 0% Page No. 115, Answer for Question No. 9
Q. 18. Explain the types of debentures 3
‘Ans. See on Page No. 124, Answer for Question No, |
Or
X Limited purchased a business for % 4,00,000. The purchase
Pane (nas Paid by 6% debentures of 8 4,00,000 isonet at 10% premium,
Pass the necessary journal entries in the poate of X Lid,
Gry See, o” Page No. 132, Answer for Question No. 7.
Q. 19. Calculate cash flow from perating activities from the
following information : 3
Particulars BEE Gree
z z
Profit & Loss A/c 120,000] 1,10,000
Debtors 62,000 0,000
Outstanding Rent 42,000] 24,000
Prepaid Insurance 4,000 8,000
Creditors 38,000} 26,000 |
Goodwill 76,000} 80,000"""
        ),
        AccountancySourcePage(
            pdfPage = 16,
            text = """Ans. See on Page No. 166, Answer for Question No. 2. —
or
Write five ‘examples of cash inflow and cash outflow.
Ans. See on Page No, 165, Answer for Question No. 7
Q 20. Amit and Babu are partners in the ratio of 3 : 2. ‘They
admit Charu for & share in profits. Interest on capital is payable @
6% Pa. Amit Personally guaranteed that Charu’s share of profit after
charging interest on capital would not be less than % 30,000.
Partner's capital ‘were—Amit & 2,50,000; Babu Z 2,00,000 and
Charu % 1,50,000. The profit for the year before charging interest on
capital was T 1,50,000. If the new Profit sharing ratio is 3: 2 : 1,
Prepare Profit & Loss Appropriation Account, 4
Ams. See on Page No. 39, Answer for Question No. 10.
Or
A and B are partners in the ratio of 3 : 1 with capital of
% 10,000 and % 8,000. According to partnership deed B will get an
annual salary of € 2,000. Interest on capital is payable @ 6% p.a. The
net profit of the firm before above adjustments is ® 8,000, The drawings
of A and B are % 2,000 and & 1,500 respectively.
Prepare Profit & Loss Appropriation Account and Partners’
Capital Account.
Ans. See on Page No. 36, Answer for Question No. 6.
Q. 21. Why is revaluation account opened ? What journal entries
are passed for revaluation of assets and liabilities of the firm ? 4
Ans. See on Page No. 56, Answer for Question No. 3.
Or
Mukherjee and Chatterjee carry a business in partnership. They
share Profit and Loss in the ratio of 2/5 and 3/5 respectively. On Ist
April, 2023 their Balance Sheet was as follows :
Tbs Toa
: :
Creditors 2,487 | Cash in Hand 142
Capital a/e Cash at Bank 2,385,
Mukherjee 6,810 | Debtors 1,100
Chatterjee 6,810 | Stock 3,600
Buildings 8,000
16,107
On that date, they admit Banerjee, giving him 1/3 share of Profit
on the following conditions :"""
        ),
        AccountancySourcePage(
            pdfPage = 17,
            text = """we |
"BGI | Adhyayan Accountancy : Class xi (2027,
Lee furniture are to be depreciated by 121»,
(@ Stock and fur 2
Building Is to be appreciated by & 1,500,
(iy Create 8% bad debls reserve on debtors,
(iv) Banerjee has to bring % 6,000 as Capital ang z 4,000 fop
will.
GoodwrTom the above information, prepare revaluation and Partnen
capital accounts. .
‘Ans. See on Page No. 68, Answer for Question No, 23
2 Surabhi shareholder Holding ${'$'},000 shares of & 10
did not pay the allotment money of € 4 per share (including Premiun,
of € 2) and the fist and inal call of ® 3 per share. Her share wi
forfeited after first and final call. .
Give journal entry for forfeiture of shares.
‘Ans. See on Page No. 117, Answer for Question No, 12. ‘
Or
Anupam Lid. issued 2,000 shares of € 10 each at a premiy
of € 2 each, of which % 2 on application, Z 5 on allotment Gineludine |
Premium), 3 on first call and € 2 on final call were due. Mie ioe?
mo had 100 shares, could not pay the allotment and call amen?
After final call, his shares were forfeited. All the forfeited shares
were re-issued at & 11 fully paid-up. Pass entries for forfeit
were eiture and
Ans. See on Page No. 118, Answer for Question No. 16,
_ 2 Explain the detail about the significance of the financial |
‘Ans. See on Page No. 140, Answer for Question No. 2. ‘
Or
Write the essential qualities of a good financial states it,
Ans. See on Page No. 141, Answer for Question No. ca
[om No. 3.
Model Question Paper 2027: Set=IV
Q. 1. Multiple Choice Questions ; 1x 6=6 |
(@ Among the following which is not a use of cash ?
® Inrease of long-term loans(b) Redemption of debentures
. © Sr tse of Investment (4) Loss from operation, |
@ _ rate on calls on arrears ‘on shares must not exceed.
% b) 5%
hy ase of a partner’s death the amount due to him is paid
(a) Legal Representative i |
R (b) Remaining Partners
(©) Surviving family members @) Creditors.
—"""
        ),
        AccountancySourcePage(
            pdfPage = 18,
            text = """Model Question Paper 2027 : Set-IV Br: 9)
(iv) Goodwill is :
(a) A floating assets (b) A fixed assets
(©) A tangible assets (d) A fictitious asset.
(v) The ratio in which old partners agree to sacrifice in favour
of new partner is called
(a) Gaining Ratio (b) Sacrificing Ratio
(©) New Profit-Loss Ratio. (d) Old Profit-Loss Ratio.
(vi) The liability of a partner in a partnership firm is:
(@) Limited
(b) Unlimited
(c) Both limited & unlimited
(d) Dependent on the partnership deed.
‘Ans. i) (a, GH) (2), (it) (a), Gv) (0), (9) (0), (WD (OY
Q. 2. Fill in the Blanks : 1x6=6
G) Sale of property 8 worn-sennnn type of activity
Gi) Current liabilities are settled within 1mm ‘months.
ii) The decision of forfeiting the shares is taken BY rrr
of company.
(iv) On dissolution of a firm, bank overdraft is transformed to
(9) Premium brought by new partner is distributed to old partners
fi ssi FH.
(vi) Partnership originates With ncn
‘Ans. (i) Investment, (i) 12, (ii) Board of Directors,
(iv) Realisation, (¥) Sacrificing, (vi) Contract/agreement.
Q. 3. True/False : 1x6=6
( The financial statements of a company also include cash flow
statement.
(ii) Mortgaged debentures are called secured debentures.
(iii) Capital Reserves are created from capital profits.
(iv) Retiring partner/deceased partner may be paid in one lump-
sum or instalments with interest.
(¥) Goodwill is an intangible asset.
(vi) Each partner must have capacity to contract.
‘Ans. (i) True, (ii) True, (iii) True, (iv) True, (v) True,
(vi) True.
Q. 4. Mateh the Followings : 1x7=7
(@ Liquidity ratio (@) Interest
Gi) Debentureholders (b) Over subscription
(iii) Return of debentures (c) Short-term solvency
(iv) Applications received in _(d) Average Profit
excess of issued shares"""
        ),
        AccountancySourcePage(
            pdfPage = 19,
            text = """799% | Accountancy : Class x), 02
ae (6) Creditors of Compa,
(9) Loan by Parner (Absence of pan
(vi) Valuation of Goodwil deed Partnershin
(vit) Equal profit & loss sharing (g) Internal liabilities
Jans. (D > (2) > (2) (HD > (a), v) + (y, Os
i) > @, (i) > (©. :
Q. 5. Answer in One Word/Sentence : Ix,
@ What type of activity of cash flows is receipts of cas, from
‘customers ?-
(ii) Which ratios are primarily measures of retum ?
(Gil) The persons by whom a company is established are called 9
(6) Aika, Mai and Khushi are partners sharing profi
rato of Ss 3: 2. Mahi ete from the fm. What wy ft
the new profit sharing ratio ?
(*) What is the basis of valuation of goodwill 2
(vi) When a firm can pay interest on partner's capital account >
(ii) The agreement to share profits and losses is called
Ans. () Operating activities, (i) Return on Capital Empoyey
Ratio, i) Promoter, i) 5: 2, (9) No. of years of pune’!
nature of profit, (vi) When mentioned in Partnership deed,
(vii) Partnership.
Q. 6. Sonu withdraws % 5,000 at the beginning of each month,
Fre rate of interest on drawings is 10% paa. Calculate interae
drawings. 2
‘Ans. See on Page No. 34, Answer for Question No. 1
Or
What is partnership deed ?
‘Ans, See on Page No. 30, Answer for Question No. 6.
Say, Aina B share profs in a firm in the ratio of 1:3
future, Ftd omaha Keep their profit sharing ratio equal
future. Find out the gain or sacrifice of each partner, 2
‘Ans. See on Page No. 47, Answer for Question No. 3,
Or
Anshi and Ayushi are Partners in the ratio of 3:2, They admit
Aman for i share which he acquired Zh from Ansbi and iy from
Ayushi. Calculate new profit sharing ratio,
Os, = on Pate No. 61, Answer for Question No. 8
Qf Shubham, and Saloni are partocee firm sharing
Shubnat losses inthe ratio of ${'$'}3.27. Sqieen retires from the firm.
farts and decided to share fares Profit and losses in the
ratio of 2 : 1. Calculate their gaining ratio, 2
‘Ans. See-on Page No. 76, Answer fee Question No. 3
|
i"""
        ),
        AccountancySourcePage(
            pdfPage = 20,
            text = """ntancy : Class XII (20;
TBAT | Accountancy 27)
2) Working Capital © 720,000
) Current Liabilities €2,40,000. or ae
ns, See on Page No. 156, Answer for Question
. 15, What is ensh flow statement ? 2
‘Ans. See on Page No. 160, Answer for Question No. 5.
. Or
What is meant by cash equivatent ?
Ans. See on Page No. 159, Answer for Question No. 3,
Q. 16, Write the circumstances for retirement of partner on
an existing partnership firm. 3
‘ans See on Page No. 75, Answer for Question No. 3
Or
A and B are partners in the ratio of 3:2, Their Balance Sheet
on 31st March, 2015 is as under :
Balance Sheet
Tabi ‘see [Anwar
Uae _ : as cont
Capitals Machine 20,000
A 20,000 | Stock 16,000
B 15,000 | Debtors 15,000
General Reserve 15,000 | cash 500
Creditors 7,500 | Bank 6.000
57.500
[${'$'}7500] 57.500.
B retires on 31st March, 2015 on following terms :
(1) Reduce machine by 7% and stock by 15%,
2) Create a provision on debtors 5%,
3) Create a provision on ereditros 2%,
Prepare Revaluation Account,
Ors See on Page No. 80, Answer for Question No. 10
17: Explain characteristics of a company, 3
p Ans. See on Page No. 103, Answer for Question No, 4,
Kumar Limited ‘
Lid. Kumar Limited ised 9 y stares of 30.000 from Bhanu Oil
What journal entries will be made it tre Share S268 fly paid up.
and (ii) at premium 20%. Me shares are issued (i) at par
Ans. See on Page No. 114, Answer f;
< ©. 114, Answer for Question No. §
Q. 18. Explain any thr eter ae. &.
Ans. Sect age anne SMMEACETscs of dcheotaey, 3
» Answer for Question No, |
ee"""
        ),
        AccountancySourcePage(
            pdfPage = 21,
            text = """Model Question Paper 2027: set-IV | {U2BI)
Or
Gupta Limited issued 10,000, 12% debentures of 100 each
payable 30 on application and remaining amount on allotment. The
public applied for 9,000 debentures which were fully allotted and all
the relevant allotment money was duly received. Give journal entries
in the books of Gupta Ltd.
‘Ans. See on Page No. 132, Answer for Question No. 8.
Q. 19. Calculate Cash Flow from Investment Activities from
following informations : 3
(i Sale of part of Building with profit % 8,00,000.
(ii) A part of Plant whose value was 7 12,000 was sold at
profit of & 2,000.
(ii) Sale of Investment of & 6,00,000 at a loss of € 30,000.
(iv) Dividend received % 50,000.
‘Ans. See on Page No. 168, Answer for Question No. 5.
Or
What are the items included in cash flow from operating activities
and investment activities.
‘Ans. See on Page No. 165, Answer for Question No. 6.
Q. 20. Kajal and Kamini share profits and losses in the ratio of
3:2. They admit Rahul as a partner with 1/4 share in profits with a
guarantee that his share of profit shall be at least & 50,000. The net
profit of the firm for the year ending 31° March, 2015 was & 1,60,000.
Prepare Profit & Loss Appropriation a/c. 4
‘Ans. See on Page No. 38, Answer for Question No. 9.
Or
Ravi and Rohit are equal partners. Their capitals are % 40,000
and % 80,000 respectively. After the accounts for the year have been
prepared it is discovered that interest on capital at 5% p.a. as provided
in the partnership agreement has not be credited to the capital accounts
before distributing of profit. It is decided to make an adjustment entry
at the beginning of next year. Record the necessary journal entry.
Ans. See on Page No. 36, Answer for Question No. 7.
Q. 21. What are the causes of composition of goodwill? 4
Ans. See on Page No. 56, Answer for Question No. 4
Or
Given below is the Balance sheet of A & B who are carrying on
partnership business as on 31st March, 2017. A & B share profits in
the ratio 2 : 1.
Balance Sheet as on 31st March, 2017
Liabilities [Amount] Assets [ Amount
z z
Bills Payable 10,000 | Cash in Hand 10,000"""
        ),
        AccountancySourcePage(
            pdfPage = 22,
            text = """|
— '58,000 | Cash at Bank 40,000
Sundry Creditors 2,000 | Sundry Debtors 60,000
‘Outstanding Exp. ~~ 40/000
Capital 1,80,000 Plant and Machinery 1,00,000 |
7 1,50,000 | 3,30,000 | Building 150,000 |
4,00,000 | 400,000
—— |
C is admitted as a partner on the date of balance sheet on the
ing terms = |
‘orowity C wil bring € 1,00,000 as his capital and & 60,000 as his
share of goodwill for 1/4 share in profit.
(2) Plant is to be appreciated to & 1,20,000 and the value of
building is to be appreciated by 10%.
) Stock is depreciated by % 4,000,
(4) A provision for doubtful debts is to be created at 5% on
debtors.
(S) Creditors were unrecorded to extent of T 1,000.
Prepare Revaluation a/c and Partner’s Capital a/c. |
Ans. See on Page No. 66, Answer for Question No. 22.
Q. 22. ABC Ltd. purchased a building worth % 5,40,000 from |
XYZ Ltd. and the payment was made by the issue of shares of T 100
each issued at 20% premium. Give necessary journal entries in the
books of ABC Ltd. 4
Ams. See on Page No. 116, Answer for Question No. 11.
Or |
A company issued 25,000 equity shares of € 10 each on which
the amount was payable as follows :
Application—z 2, Allotment—z 4 and Ist & Final call—¥ 4,
Application money received for 30,000 shares. The excess amount
received on application will be adjusted in allotment. |
Give journal entries in the books of the company. |
Ans. See on Page No. 112, Answer for Question No. 6.
Q. 23. Write the essential qualities of a good financial
statement. 4
Ans. See on Page No. 141, Answer for Question No. 3.
Or
‘Under which main head and sub-head of Equity and Liabilities
will the following be shown in a company’s Balance Sheet as per
Schedule 111.
(1) Debentures,
(2) Public Deposits,
(3) Capital Reserve,
(4) Forfeited Shares Account.
Ams. See on Page No. 138, Answer for Question No. 7."""
        ),
        AccountancySourcePage(
            pdfPage = 23,
            text = """ee
Part 1: Partnership Accounts
SS ership Accounts |
ACCOUNTING FOR
PARTNERSHIP :
CHAPTER BASIC CONCEPTS
EEL
Se eeeeeeenessenessensessenessssenen)
DP Multiple Choice Questions
1, Partnership business operates as per provision of : (2025)
(a) Indian Partnership Act, 1930,
(b) Indian Partnership Act, 1932,
(©) Company Act, 1956,
(@) Indian Partnership Act, 1931
2. The liability of a partner in a partnership firm is :
(a) Limited,
(b) Unlimited,
(©) Both limited and unlimited,
(@) Dependent on the partnership deed.
3. What is the minimum number of partners required to form a
partnership firm ?
(a) 2, (b) 5,
(©) 10, (@) 15.
4. The maximum number of members in a partnership firm must
be: (2025)
(@) 100, (b) 50,
(©) 200, (@) 75.
5. The essential element of partnership is : (2022)
(a) To share loss, (b) To share loss & profit both,
(©) To share profit, (@) To share assets
6. In the absence of partnership deed, interest on capital :
(2024, 26)
(@) 6%, (&) 10%,
(©) 12%, (@) Not allowed.
7. Interest on partners drawings in the absence of partnership
deed : (2023)"""
        ),
        AccountancySourcePage(
            pdfPage = 24,
            text = """BBE | Pariksha Adhyayon Accountancy: Class Xil (2027)
© @) ® ri ned
om : (@) No interest. |
. st on drawings is :
* avid seine, (6) Income of partners, |
(©) Income of firm, (d) None of these,
9. Preparation of partnership deed is : Qo19) |
(a) Compulsory, (b) Voluntary,
(©) Partly compulsory, (@) Partly voluntary.
10. If a partner provides a loan to the firm in the absence of a
partnership deed, what is the interest rate on the loan ? |
(@) 5% pa., (b) 6% pa., |
(©) 8% pa., (d) No interest is allowed.
Ans. 1. (b), 2. (b), 3. (@), 4. (b), 5. (b), 6. (4), 7. (A), 8: (©), 9. (b), |
10. (b).
D> Fill in the Blanks
1. In fixed capital method, the capital accounts always show .....
balance. (2023)
2. The registration of partnership firm i noe |
3. Partnership originates With... 2019, 23)
4. By product method, interest on ....... is calculated. (2020)
5. -sssune account is also prepared in fixed capital method. (2024)
6. In the absence of a partnership deed the distribution of profit/loss
between partners is done in the «nun» Pati. (2025)
7, All the partners are collectively called a8 eos.cccoo. (2026) |
8. The document containing the terms and conditions of a partnership |
is called the sun
9. The maximum number of partners in a partnership firm is regulated |
by the ne Act.
Ans. 1. credit, 2. not compulsory, 3. agreement/contract, 4. drawings,
5. partner’s current account, 6. equal, 7, firm, 8. Partnership deed,
9. Companies. |
DP True/False
1, Partner’s loan is an internal liability |
2, In the absence of partnership deed the interest on capital shall be paid
@ 6% per annum.
3. The Partnership Act 1932, is applicable in partnership firm. (2019)
4. To prepare partnership deed is compulsory. (2024, 26)
5. Partnership agreement is always in writing. (2022)
6. Each partner must have capacity to contract, (2025)
7. A minor cannot be a partner in a partnership firm. |"""
        ),
        AccountancySourcePage(
            pdfPage = 25,
            text = """Accounting for Partnership : Basic Concepts | {/2@)
8, Interest on partner's drawings is a charge against profits
9. In the absence of an agreement, a partner is entitled to a salary.
Ans. 1. True, 2. True, 3. False, 4. False, §. False, 6. True, 7. False,
8, False, 9. False.
D> Match the Columns
w ps
1. Preparation of partnership deed (2022) (a) Partner's loan
2, Equal profit & loss sharing ratio (2023) (b) Absence of partnership
deed
3. Interest on Drawing (2024) (¢) Product Method
4. Internal liability of the firm (2022) (d) Is not compulsory
${'$'}. Only individuals, (2020) (e) Can become partner
6, In absence of Partnership Deed (2025) (f) No interest is paid on
capital
7. Loss of P/L Appropriation A/c (2026) (g) Debit of Partner's
Capital A/e
8, Profit of P/L Appropriation A/c (2026) (h) Credit of Partner's
Capital Ale
Ans. 1. > (d), 2. > (b), 3. > (©), 4. 3 @), 8. > (©), 6 > (D,
7.5 (@), & > (h).
D> Answer in One Word/Sentence
1, How much interest is payable on the loan of a partner in the absene
of partnership deed ? (2023)
2. The capital withdrawn by the partners for personal use is
termed as.
3. Which account is also prepared alongwith capital account in fixed
capital method ? (2023)
4. How many maximum number of partners are allowed in a
general partnership business ?
5. When a firm can pay interest on partners’ capital account ? (2020)
6. When are partners current account prepared ? (2025)
7. The agreement to share profits and losses is called.
8. The provisions of which Act applies in the absence of partnership
deed ? 2026)
9. The document that defines the relationship between the partners is
the.
Ans. 1. 6% p.a., 2. Drawings, 3. Partners current ae, 4. 50, S. When
mentioned in partnership deed, 6. Partners current account opened
when partners capital is fixed, 7. Partnership, 8. Indian Partnership
Act, 1932, 9. Partnership Deed."""
        ),
        AccountancySourcePage(
            pdfPage = 26,
            text = """BO) [ Porkaha Adhyayon Accountancy : Class Xi (2097)
‘Very Short Answer Type Questions
Q. L. What does partnership mean?
Ans. When two or more than two persons join hands together 4
conduct a legal business and agree to share profit and loss between then”
then such an arrangement is termed as partnership.
Q.2. Write the detnition of partnership according to Partnership
Act, 1932. Or (2022)
Define partnership. (2024)
Ans. Section 4 of the Indian Partnership Act defines a partnership ay
“Partnership is relation between persons who have agreed to share profits
of a business carried on by all or any one of them acting for all.”
Q. 3. What does fluctuating capital account mean ?
Ans. In fluctuating capital account, only one account is opened,
All entries related to capital of partners and other transactions such as
drawings, interest, profit etc. are recorded in this account.
Q. 4, What does fixed capital account mean ?
Ans. In fixed capital account, capital of the partners always remains
fixed and shown jin Partner’s Capital account and all other transactions
related to partners are shown in partners! current accounts,
Q. 5. What is Profit & Loss Appropriation account 2 (2022, 24)
Ans. In case of partnership business, the net profit of the business
thetansterted to P & L Appropriation account which is prepared to shoe
the apportionment or distribution of profit among the partners. |
Q. 6. What is Partnership deed ? Explain. (2023, 26) |
Or
Define Partnership Deed. (NCERT) |
Or
‘What do you meant by Partnership deed ? (2025) |
‘Ans. “A partnership deed is an agreement between the 3 of a
firm that outlines the terms and condition of ‘partnership ‘mong the pares |
It can be written or oral. |
Short Answer Type Questions |
Q 1. What are the rights of a partner 2 (2019) |
Ans. The following are the rights of partners = |
(1) Right to Participate in conduct of business : Ali the partners |
have the right to participate in the business conducted by the firm as
Partnership business is the business of partners, |
(2) Right to access to books of accounts : Ey: yartner of the |
firm, regardless of being an active or a sleeping pariner, is ehuitled to have |
access to any of the books of business and take'a copy of the same |"""
        ),
        AccountancySourcePage(
            pdfPage = 27,
            text = """—
Accounting for Partnership : Basic Concepts | "31 )
(3) Right to share profit : Partners have the right to get a _ of
profit eamed by the firm in the pre-decided profit sharing ratio. Equally,
they are also liable to bear the losses of the firm.
Q. 2. When is current capital account opened ? What are the
items which are recorded in it ?
Or
What items are recorded in Partners’ Current Accounts ?
‘Ans, Current capital account is opened when partners’ capital remains
fixed, ie., when there is no increase or decrease in partners’ capital or when
no change can be brought about in partners" capital. The following records
are made in current capital account
(J) Interest on capital
(2) Interest on drawings
G) Partners’ salary
(4) Record of profit & loss
(5) Record of any other profits.
Q. 3. Differentiate between Fixed Capital account and Fluctuating
Capital account. Or
Write any three differences between Fixed ‘Capital and Fluctuating
Capital account. Or (2019, 20)
Write any two differences between Fixed Capital Method and
Fluctuating Capital Method. (2024)
Ans. The differences between Fixed Capital account and Fluctuating
Capital account are as given below :
Basis of Fixed Capital Fluctuating Capital
Difference Account Account
1. Subject | In this account, only record | In this account, along with
Matter | of capital is made. capital, interest on capital,
commission, drawings,
interest on drawings, profit
and loss, salaries etc. is
also recorded.
2. Stability [The amount of capital] The amount of capital
always remains fixed. keeps on changing
3. Need of | Along with fixed capital | There is no need to ‘open
current account, there is also separate current account.
account a need’ to open’ current
account,
4. Balance There is always a credit | The balance of this account
balance in this account. can be debit as well as
credit
Q. 4. What is the type of liability of partners of a firm ? Explain,
Ans. The liability of the partners in a partnership firm is unlimited
Unlimited liability means that in the event of loss or dissolution of"""
        ),
        AccountancySourcePage(
            pdfPage = 28,
            text = """BBB | Accountancy: Class Xit << |
Partnership, all the partners will be Personally liable to bring in ata |
‘mount from their personal asses t repay the firm's lability
QS. Write any four characteristics of partnership. 2019, Fa
7 |
Write any two features/characteristics of partnership. (2023, 25) |
Or |
‘What is meant by partnership ? Explain chief characteristics of
Partnership. (NCERT)
{Aas When two or more than two persons join together conduct
S eBsl business under lawful contract and agree to shoes Profit and loge |
among them, then such an agreement is termed as partnership.
The following are the characteristics/features of Partnership business
(2 No, of partners : Partnership is an association of tee oF more
{han two partners. In case of banking business the ween of maximum
Brmbers 18 10, and in case of non-banking business the ‘maximum number
of members is’ 20.
(2) Legal agreement : In partnership business, there should be a
cal “greement or contract. This contract or agreement can be written,
or oral.
(3) Division of Profit and loss : The objective of Partnership is not |
only to share profit, but also to bear losses of the basracn
(4) Unlimited liability : The liability of the Partners is unlimited, |
If the assets of the firm are ‘inadequate to meet the firm’s liabilities, then
Personal assets ofthe partners can be used for payment of att liabilities
(©) Agency relationship : The relationship among the partners is |
Sraat.Sgency. A partner performs all the work on behalf cae firm and
makes the firm and other pariners responsible forthe sels dors by him,
Long Answer Type Questions
Q. 1. What do you mean by Partnership deed ? Which points |
should be mentioned at the time of preparing the deed ? Describe.
Or
‘Write four contents of partnership deed. |
Ans. The terms and conditions decided to operate the business
Feayally by the partners ‘through an agreement is known as partnership
deed. It can be in written as well as oral. All partners may include some
points of their choice in the partnership deed ‘with thelr rata! Consent
However, there are certain points which are included in. almost all
partnership deeds, which are as follows a |
(1) Name of the firm, address, operational area and nature of business. |
(2) Name of each partner, address and their individual business, if =
(3) Capital employed by partners and its form, their drawings an
interest thereon,
)"""
        ),
        AccountancySourcePage(
            pdfPage = 29,
            text = """Accounting for Partnership : Basic Concepts | Tg)
(4) What will be the working period of the firm.
(5) Determination of profit-sharing ratio.
(6) Remuneration, salary, commission, etc. to be paid to partners.
(7) Method for valuation of goodwill of the firm.
(8) Process of admission of a new partner, retirement and death of
1 partner and settlement of accounts.
(9) Determination of rate of interest on additional capital and loan
provided by a partner.
(10) Valuation of goodwill at the time of admission, retirement and
death of a partner.
(11) Who all will have the right to operate the firm's bank account.
(12) Process of settlement of account at the time of dissolution of
firm.
(13) Audit of accounts.
(14) Process of settlement of disputes among partners.
(15) Situations under which the partnership firm can be dissolved.
Q. 2. Deseribe the provisions applicable in the absence of
Partnership deed on the following basis : (2026)
(i) Profit & Loss distribution,
(ii) Interest on Loan given by a parnter,
(iii) Remuneration (of Partners),
(iv) Interest on Drawings.
Ans. According to the Indian Partnership Act, 1932, in the absence
of a Partnership Deed (written agreement), the following provisions apply
(1) Profit and Loss Sharing : If there is no written agreement
among the partners, the profits and losses of the firm must be shared equally
by all partners,
(2) Remuneration of Partners : No Partner is entitled to receive
any salary, commission or remuneration for participating in the conduct or
management of the firm’s business.
(3) Interest on Loan by a Partner : If a Partner provides a loan
to the firm, they are entitled to receive interest at a rate of 6% per annum.
Payment of this interest is mandatory, even if the firm makes no profit.
(4) Interest on Drawings : No interest will be charged by the firm
on the drawings (money withdrawn for personal use) made by the partners.
Q.3. State the rules applicable in the absence of partnership
deed. Or (2019, 22)
State those major provisions which are applicable in absence of
partnership deed. Or
Discuss the main provisions of the Indian Partnership Act, 1932
that are relevant to partnership account if there is no partnership
deed. (NCERT; 2025)
Ans. In the absence of partnership deed, the following rules are
applicable"""
        ),
        AccountancySourcePage(
            pdfPage = 30,
            text = """"BA | Accountancy : Class Xil (2027)
(1) Right to participate in operation of the business by all the partners,
{2) Distribution of profit and loss shall be done in equal ratio.
{G) No interest will be paid on capital :
{@) Interest on loan @ 6% pa. will be paid to the pariner providing
the loan to the firm. 7
(5) All the partners will operate the business with honesty and full
integrity | ;
6) Any dispute among the partners will be resolved by opinion of
majority.
(7) New partners will be admitted by the consent of all the partners,
(8) All the partners must have the right to inspect the books of
account.
(8) Assets of the firm to be used for operating the firm's business, |
Numerical Questions
Q. 1. Sonu withdraws 5,000 at the beginning of each month.
The rate of interest on drawings is 10% p.a. Calculate interest on
. ‘ul 10, 6S ee |
fol. Interest on Drawings= 60,000 x 12. x 6&3.
"ings: 1,000 100 1
= 3,250.
Q. 2. Apoory withdraws & 3,000 at the |
busin ( end of each month from
or oe pa fr personal use, Calculate interest on Apoorv’s drawings @ |
(2026)
Sol. Interest on Drawings = 26:000*9%*5:5._ |
Oa east ca Toox12 = * 1,485 |
. 3. Radha is a partner is 5
payable on drawings. Caleulte interest on draweg te merest |
(© € 10,000 is withdrawn on Ist day of ever rs |
(i) & 10,000 is withdrawn on end of every reonthe |
(iil) & 10,000 is witha sry month. |
Sol. Interest on Drawings in middle of every month.
@-—1,20,000 x 10 ,, 65 |
000 « Tog * Ga = 6,500
ii) 1,20,000 x 1, 5:5 |
.000 « Toy * Tp = ¥ 5,500 |
(iii) 1,20,000 x 10. , 6
ot 000 * Foy * Ty =F 6,000 |
. 4. On Ist April the balance in
A & Bare 815,000 and € 10,000. On Ist Octane ay scout of |
ober, 2023, A introduced |
a |"""
        ),
        AccountancySourcePage(
            pdfPage = 31,
            text = """Class XI (202;
7
Akshay, 60,000
se San
Qe Snap
psi
sii i 2 ith capital of
Q. 6. A and B are partners in the ratio = 3 oa's wil ast a
ir
% 10,000 and & 8,000. According to p: rtnership sue @ 6% pa. The
Samual salary af € 2,00, Interest on capital is payable @ 6% pt The
net profit of the firm before above adjustments is € 8,000. es
of A and B are % 2,000 and % 1,500 respectively. 4 Partners?
Prepare Profit & Loss Appropriation Account an “ng
Capital Account. _ )
‘Sol. Profit & Loss Appropriation Account |
Parcalas [Amount] Particulars | Amount
z z
‘To B’s Salaries ale 2,000 | By Net Profit b/d 8,000
Tate |
A 600
3 8) 100
te Potton
Capital ale :
* 10
; 15 | as
[8,000] 5,000
Partners’ Capital Accounts |
ai pe
©. 7. Ravi and Rohit are equal partners. Their capitals are
% 40,000 and % 80,000 respectively. After the accounts for the Year
have been prepared it is discovered that interest on capital at 5% p.a.
as provided in the partnership agreement has not be credited to the
capital accounts before distributing of profit. It is decided to make an
adjustment entry at the beginning of next year. Record the necessary
journal entry. 00)
|"""
        ),
        AccountancySourcePage(
            pdfPage = 32,
            text = """aN
Accounting for Partnership : Basic Concepts | 37
Sol.
Difference
Partners | “Amount Actually | Amount tobe| py, Cr
Credited Credited
z z z z
Ravi 3,000 2,000 1,000 =
Rohit 3,000 4,000 = 1,000
Journal Entry
L. | Amount] Amount
Date Particulars EF] @r). | (ce)
z z
Ravi’s Capital a/c Dr. 1,000
To Rohit’s Capital ale 1,000
(Being adjustment of interest on capital
adjusted)
Q. 8. Kumud, Sumud and Kirti started partnership in the ratio
of 4 : 3 : 3 respectively on 1-4-2016. Kumud personally guaranteed
that Kirti shared of profit after charging interest on capital @ 5% p.a.
would not be less than % 40,000 in any year. The capital contributed
by them was & 3,00,000, % 2,00,000 and & 1,50,000 respectively. The
Profit of the firm was & 1,60,000 for the year ended 31 March, 2017.
Prepare Profit & Loss Appropriation account. (2022)
Sol. Profit & Loss Appropriation A/e
z z
To Interest on Capital By Net Profit 1,60,000
Kumud 15,000
Sumud 10,000
Kini 7,500 | 32,500
To Profit Transferred to
Partners’ Capital ale:
Kumud (51,000 — 1,750) | 49,250
Sumud 38,250
Kini (38,250+ 1,750) | 40,000
},60,000. 1,60,000-
—"""
        ),
        AccountancySourcePage(
            pdfPage = 33,
            text = """ncy : Clas
"38 shivtl Paras Adhyoyn ASST = =m Go)
Kamini share profits and losses in the ratio of
Q. 9. Kajal and Kamit tener with 1/4 share in profits with
43:2. They admit Rahul as a part a
Pesticaattong ‘at profit shall be at least € 50,000. The net
guarantee that his share of P nl Oe aia, 415 vas Loa
profit of the firm for the year ending J 60,000,
Prepare Profit & Loss Appropriation a/c 2020)
Sol. Profit & Loss Appropriation Account
(For the year ending 31st March, 2015) |
Farias [Amount] —_—Partcwars —TAmownr |
z z |
‘To Profit Transferred to By Net Profit as Per Profit | 1,60,000 |
Kajal Capital ae 72,000 & Loss we
(-) To Rahul 6,000 | 66,000
To Profit Transferred to
‘Kamini Capital a/c |
48,000 |
(-) To Rahul 4,000 | 44,000 |
‘To Rahul Capital a/c 40,000
(4) From Kajal 6,000
(+)From Kamini 4,000 | 50,000 |
[iso
Calculation of New Profit Sharing Ratio : |
Rahul's share = 5 |
Remaining share = 1 1=3 |
sien 44
Kajal’s share = 33-9
4°35" 20
Kamini’s share = 3x2 = ©
45 20
Rahul's share -t 325 |
5 20
New Profit Sharing Ratio =9: 6:5
Profit distributable 1,60,000
Kajal = 1,60,000 x 2 =
39 = 872,000 |
Kamini = 1,60,000 x ${'$'}= = 48,000
= 5
Rahul = 1,60,000 « 5 = 40,000 |
|"""
        ),
        AccountancySourcePage(
            pdfPage = 34,
            text = """‘Accounting for Partnership : Basic Concepts | |" 39)
Rahul's share is &.40,000 which is less than guaranteed amount of
50,000, therefore difference of % 10,000 will be borne by Kajal & Kamini
in 3: 2 ratio.
Q. 10. Amit and Babu are Partners in the ratio of 3 : 2, They
admit Charu for £ share in profits, Interest on capital is payable @
6% p.a. Amit personally guaranteed that Charu’s share of profit after
charging interest on capital would not be less than % 30,000.
Partner’s capital were—Amit 7 2,50,000; Babu % 2,00,000 and
Charu & 1,50,000. The profit for the year before charging interest on
capital was % 150,000. If the new profit sharing ratio is 3: 2: 1,
Prepare Profit & Loss Appropriation Account. (2023)
Sol.
Profit & loss Appropriation Account
Particulars [Amount] Particulars [Amount
z z
To Interest on Capital By Net Profit 1,50,000
Amit 25,000
Babu 20,000
Chara 15,000 | 60,000
To Profit Transfered to
Capita ae
‘Amit eap. ale 45,000
Less : Chara deficiency
15,000 | _30,000
Babu Cap. ale 30,000
Charu Cap ae 15,000
Add : Gurantee by
Amit 15,000 | 30,000
150,000
Profit = 1,50,000 ~ 60,000 = % 90,000
Share ; Amit = 45,000; Babu 30,000; Charu 15,000.
Q. 11. A, B and C are partners in a firm in the ratio of 5:3: 2.
A personally guaranteed C that his share of profit, after providing
interest on capital @ 10% p.a., would not be less than 2 22,500. The
capitals of A, B and C were & 1,20,000, & 75,000 and % 60,000. The
profit of the firm before providing interest on capital is & 1,19,250.
Prepare Profit & Loss Appropriation Account. (2024)"""
        ),
        AccountancySourcePage(
            pdfPage = 35,
            text = """"9G" | Accountancy : Class XII (2027)
"Sob Profit & loss Appropriation Account
Paris [Anwwat Farle [Ramm
z z
fo Interest on Capital a/e By Profit bid 119.259
PK al 12,000
7,500
B ;
c 6,000
To Profit transfered to
Capital ale
As 46,875
Less :C' deficiency 3,750 43,125
Bis 28,125
cs 18,750
Add: Share from A_3,750| 22,500
Liao
—— ——
Q. 12. Sanjeev and Nahar share profits and losses in the ratio of
221, From January 1°, 2016, they admit Jain into their firm who is
oe even & share of 1/10 of the profits with a guaranteed minimum
of € 25,000. Sanjeev and Nahar continue to share Profits as before but |
Tato of 3 cy ad deficiency on account of guarantee to Jain in ot
Dane of 3 : 2 respectively. The profit of the firm for the year ending
Recember 31, 2016 amounted to & 1,20,000. Prepare Prien & Loss
Appropriation Account, (2025) |
Sol___Profit & Loss Appropriation Account
Harte [aout] Prteuiy Taga
z z
To Profit Transferred to By Net Profit 1.20000 |
Capital ae
Sanjeev (72,000-7,800) | 64,200
Nahar (36,000~ 5,200) | 30,800
Jain (12,000 + 7,800 +] 25,000
5,200)
1.20,000
20,000] L.20
Share of Jain in Profit |
1,20,000% 14; = = 12,000
Gurantee of Profit to Jain = % 25.000
Peficiency in Profit Guaranteed to Jain = @ 13,000"""
        ),
        AccountancySourcePage(
            pdfPage = 36,
            text = """‘Accounting for Partnership : Basic Concepts a
Deficiency of € 13,000 will be borne by Sanjeev & Nahar
Remaining profit = 1,20,000 ~ 12,000 = 1,08,000
hare of Sanjeev = 1,08,000% > = 72,000
share of Near = Los ooo » 5 = 36000
Deficiency borne by Sanjeev 13,000 x3 = 7,800
Deficiency bome by Nahar = 13,000%2= 5,200
Q. 13. A, B and C are partners in the ratio of 5: 4: 1. C is
given # guarantee that his share of profit, in any year will not be less
aver g ${'$'}0,000. If any shortfall in the profit of C is to be borne by
cea dB in the ratio of 8 : 2. Prepare Profit & Loss Appropriation
‘Account if the Profit of the year is € 3,50,000.
Sol. Profit & Loss Appropriation A/c
; “Amount ; Amount
Paras - Particulars ra
z z
“To Profit Tansfered 0 By Net Profit 3,50,000
Capital ve
1£0,75,000~ 12,000) | 1,63,000
(140,000 -3,000) | 1,37,000
€ (35,000 + 12,000 +| 50,000
3,000)
3,50,000 3,50/000_
C's share of profit = 3,50,000* 75 = 35,000
Guaranted profit of C = 50,000
Deficiency in guaranted profit of C
~ 50,000 ~ 35,000 = 15,000
As Profit = 3,${'$'}0,000>% = 1,75,000
7 B's Profit = 3,50,000% =1,40,000
Deficiency bome by A = 15,000 % = 12,000
Deficiency bome by B= 15,000*-2= 3,000"""
        )

    )
}

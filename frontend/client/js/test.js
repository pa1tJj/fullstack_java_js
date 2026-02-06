export function getBtn(callBackData) {
    document.querySelector("#box").addEventListener("click", function(e) {
            if(e.target.closest(".btnAD")) {
                callBackData(e.target.dataset.id);
            }
        })
}
